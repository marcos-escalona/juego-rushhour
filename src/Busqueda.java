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

    // QUE: Realiza la busqueda segun un tipo de estrategia vista en clase
    // PORQUE: Se necesita para explorar los estados desde el inicial hasta encontrar la solucion
    public List<String> buscar(String estadoInicial, String estrategia, int profMax, int heuristica) {

        TN = CN = EN = DF = 0;
        long t0 = System.nanoTime();

        // Nodo raiz
        Nodo nodoRaiz = new Nodo(0, null, "___", estadoInicial, 0, 0, heuristica, estrategia);
        ListaNodos.put(0, nodoRaiz);
        frontera.agregarNodo(nodoRaiz);
        TN++;

        Sucesor generaSucesores = new Sucesor();

        while (!frontera.estaVacia()) {
            
            Nodo actual = frontera.extraerNodo();

            // Coprobamos si el estado es el objetivo
            if (Rushhour.EstadoObjetivo(actual.estado)) {
                long t1 = System.nanoTime();
                ET = (t1 - t0) / 1000;

                List<Nodo> camino = new ArrayList<>();
                List<String> resultado = new ArrayList<>();

                while (actual != null) {
                    camino.add(actual);
                    actual = actual.padre;
                }
                Collections.reverse(camino);

                for (Nodo n : camino)
                    resultado.add(n.toString());

                return resultado;

            } else if (poda(actual) || (profMax != -1 && actual.profundidad >= profMax)){
                CN++; // Podamos si el estado esta visitado
            } else {
                List<Sucesor> sucesores = generaSucesores.obtenerSucesores(actual.estado);

                visitados.put(actual.getEstado(), Math.abs(actual.getValor()));
                EN++;

                for (int i =0; i<sucesores.size(); i++) {
                    Sucesor suc = sucesores.get(i);
                    String accion = suc.getMovimiento();
                    String nuevoEstado = suc.getNuevoEstado();
                    int costePaso = suc.getCoste();

                    int nuevoCoste = actual.costo + costePaso;
                    int nuevaProf = actual.profundidad + 1;

                    Nodo nuevo = new Nodo(TN, actual, accion, nuevoEstado, nuevoCoste, nuevaProf, heuristica, estrategia);

                    ListaNodos.put(TN, nuevo);
                    TN++;

                    if (nuevo.profundidad > DF) DF = nuevo.profundidad;

                    frontera.agregarNodo(nuevo);
                }
            }
        }

        long t1 = System.nanoTime();
        ET = (t1 - t0) / 1000;
        return null;
    }

    // QUE: Poda de nodos
    // PORQUE: Se necesita para evitar visitar nodos visitados o peores segun su estrategia (utilizando el valo)
    public boolean poda (Nodo actual) {
        return this.visitados.get(actual.estado) != null && visitados.get(actual.estado) <= Math.abs(actual.getValor());
    }

    // QUE: Muestra estadisticas de la busqueda
    // PORQUE: Se necesita para analizar rendimiento y eficacia del algoritmo usando --stats
    public void mostrarEstadisticas() {
        System.out.println("\nET: " + ET); // El tiempo de ejecucion (µs)
        System.out.println("TN: " + TN); // total nodos generados
        System.out.println("EN: " + EN); // Los nodos expandidos
        System.out.println("CN: " + CN); // Los nodos podados
        System.out.println("DF: " + DF); // La profundidad maxima
    }

}


