import java.util.*;

public class Busqueda {
    private Set<String> visitados;
    private LinkedList<Nodo> frontera;

    private long ET;  // tiempo ejecucion
    private int TN;   // total nodos generados
    private int CN;   // nodos podados
    private int EN;   // nodos expandidos
    private int DF;   // profundidad maxima

    public Busqueda() {
        visitados = new HashSet<>();
    }


    public Nodo buscar(String estadoInicial, String estrategia) {
        long t0 = System.nanoTime();
        TN = CN = EN = DF = 0;

        Nodo inicial = new Nodo(estadoInicial, "___", null, 0, estrategia);

        return null;
    }
    
    public void mostrarEstadisticas() {
        System.out.println(" El tiempo de ejecucion (µs): " + ET);
        System.out.println(" El total de nodos generados: " + TN);
        System.out.println(" Los nodos podados: " + CN);
        System.out.println(" Los nodos expandidos: " + EN);
        System.out.println(" La profundidad maxima: " + DF);
    }
}
