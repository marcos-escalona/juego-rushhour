import java.util.*;

public class Busqueda {

    private Map<String, Integer> visitados;
    private Frontera frontera;
    private Map<Integer, Nodo> ListaNodos;

    private long ET;  // tiempo ejecucion
    private int TN;   // total nodos generados
    private int CN;   // nodos podados
    private int EN;   // nodos expandidos
    private int DF;   // profundidad maxima

    // QUE: Constructor de Busqueda
    // PORQUE: Se necesita para inicar las estructuras necesarias para la busqueda
    public Busqueda() {
        frontera = new Frontera();
        visitados = new HashMap<>();
        ListaNodos = new HashMap<>();
    }

    // QUE: Metodo principal que realiza la busqueda segun un tipo de estrategia vista en clase
    // PORQUE: Se necesita para explorar los estados desde el inicial hasta encontrar la solucion
    public List<String> buscar(String estadoInicial, String estrategia, int profMax) {

        TN = CN = EN = DF = 0;
        long t0 = System.nanoTime();

        frontera = new Frontera(); // reinicia frontera
        ListaNodos.clear();
        visitados.clear();

        // Nodo raiz
        Nodo nodoRaiz = new Nodo(0, -1, "___", estadoInicial, 0, 0, 0, estrategia);
        ListaNodos.put(0, nodoRaiz);
        frontera.agregarNodo(nodoRaiz);
        TN++;

        while (!frontera.estaVacia()) {

            Nodo actual = frontera.extraerNodo();
            EN++;

            // Coprobamos si el estado es el objetivo
            if (Rushhour.EstadoObjetivo(actual.estado)) {
                long t1 = System.nanoTime();
                ET = (t1 - t0) / 1000;

                List<Nodo> camino = new ArrayList<>();
                List<String> resultado = new ArrayList<>();

                while (actual != null && actual.padre != -1) {
                    camino.add(actual);
                    actual = ListaNodos.get(actual.padre);
                }
                camino.add(ListaNodos.get(0));
                Collections.reverse(camino);

                for (Nodo n : camino)
                    resultado.add(n.toString());

                return resultado;
            }

            // Podamos si el estado esta visitado
            if (visitados.containsKey(actual.estado)) {
                CN++;
                continue;
            }

            // Poda por profundidad solo en DFS
            if (estrategia.equals("DFS") && actual.profundidad >= profMax) {
                CN++;
                continue;
            }

            // Marcamos como visitado
            switch (estrategia) {
                case "BFS": visitados.put(actual.estado, actual.profundidad); break;
                case "DFS": visitados.put(actual.estado, actual.profundidad); break;
                case "UCS": visitados.put(actual.estado, actual.costo); break;
            }

            List<String> sucesores = Rushhour.sucesores(actual.estado);
            for (String suc : sucesores) {
                String[] p = suc.split(",");
                String accion = p[0];
                String nuevoEstado = p[1];
                int costePaso = Integer.parseInt(p[2]);

                int nuevoCoste = actual.costo + costePaso;
                int nuevaProf = actual.profundidad + 1;

                boolean podar = false;
                switch (estrategia) {
                    case "DFS":
                        podar = visitados.containsKey(nuevoEstado) || nuevaProf >= profMax;
                        break;
                    case "BFS":
                        podar = visitados.containsKey(nuevoEstado);
                        break;
                    case "UCS":
                        if (visitados.containsKey(nuevoEstado) && nuevoCoste >= visitados.get(nuevoEstado))
                            podar = true;
                        break;
                }

                if (podar) {
                    CN++;
                    continue;
                }

                Nodo nuevo = new Nodo(TN, actual.id, accion, nuevoEstado, nuevoCoste, nuevaProf, 0, estrategia);
                ListaNodos.put(TN, nuevo);
                TN++;
                
                if (nuevo.profundidad > DF) DF = nuevo.profundidad;

                if (estrategia.equals("UCS")) {
                    frontera.actualizarSiMejor(nuevo); 
                } else {
                    frontera.agregarNodo(nuevo);
                }
            }
        }

        long t1 = System.nanoTime();
        ET = (t1 - t0) / 1000;
        return null;
    }

    // QUE: Muestra estadisticas de la busqueda
    // PORQUE: Se necesita para analizar rendimiento y eficacia del algoritmo usando --stats
    public void mostrarEstadisticas() {
        System.out.println("\nET: " + ET); // El tiempo de ejecucion (µs)
        System.out.println("TN: " + TN); // total nodos generados
        System.out.println("CN: " + CN); // Los nodos podados
        System.out.println("EN: " + EN); // Los nodos expandidos
        System.out.println("DF: " + DF); // La profundidad maxima
    }

}


