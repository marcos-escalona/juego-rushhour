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

    public Busqueda() {
        frontera = new Frontera();
        visitados = new HashMap<>();
        ListaNodos = new HashMap<>();
    }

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

        System.out.println("ESTADO INICIAL: " + estadoInicial);

        while (!frontera.estaVacia()) {

            Nodo actual = frontera.extraerNodo();
            EN++;

            System.out.println("¿Objetivo? " + Rushhour.EstadoObjetivo(actual.estado)
                + " comparando con: [" + actual.estado + "]");
            // Coprobamos si el estado es el objetivo
            if (Rushhour.EstadoObjetivo(actual.estado)) { // objetivo alcanzado
                long t1 = System.nanoTime();
                ET = (t1 - t0) / 1000;
                return formatearSalida(reconstruirCamino(actual));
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
                        podar = visitados.containsKey(nuevoEstado) || nuevaProf > profMax;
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
                
                System.out.println("Anadiendo nodo " + nuevo);
            }

            System.out.print("Frontera tamano=" + frontera.tamano());
            System.out.println(", Visitados tamano=" + visitados.size());
            System.out.println("Contenido de la frontera:");
            System.out.println(frontera);
            System.out.println("------------------------------");
        }

        long t1 = System.nanoTime();
        ET = (t1 - t0) / 1000;
        return null;
    }

    // Reconstruccion del camino
    private List<Nodo> reconstruirCamino(Nodo objetivo) {
        List<Nodo> camino = new ArrayList<>();
        Nodo act = objetivo;

        while (act != null && act.padre != -1) {
            camino.add(act);
            act = ListaNodos.get(act.padre);
        }
        camino.add(ListaNodos.get(0));
        Collections.reverse(camino);
        return camino;
    }

    private List<String> formatearSalida(List<Nodo> nodos) {
        List<String> s = new ArrayList<>();
        for (Nodo n : nodos) {
            s.add(n.toString());
        }
        return s;
    }

    public void mostrarEstadisticas() {
        System.out.println("\nET: " + ET); // El tiempo de ejecucion (µs)
        System.out.println("TN: " + TN); // total nodos generados
        System.out.println("CN: " + CN); // Los nodos podados
        System.out.println("EN: " + EN); // Los nodos expandidos
        System.out.println("DF: " + DF); // La profundidad maxima
    }

}


