import java.util.PriorityQueue;

public class Frontera {

    private PriorityQueue<Nodo> frontera;

    // QUE: Constructor de Frontera
    // PORQUE: Se necesita para iniciar la frontera que almacenara los nodos
    public Frontera() {
        frontera = new PriorityQueue<>();
    }

    // QUE: Agrega un nodo de forma ordenada segun la clase Nodo 
    // PORQUE: Se necesita para que la expansion sea correcta para cada tipo de estrategia
    public void agregarNodo(Nodo n) {
        frontera.add(n);
    }

    // QUE: Extrae el primer nodo de la frontera
    // PORQUE: Se necesita para expandir el siguiente nodo segun la estrategia
    public Nodo extraerNodo() {
        return frontera.poll();
    }

    // QUE: Indica si la frontera esta vacia
    // PORQUE: Se necesita para controlar el ciclo de busqueda
    public boolean estaVacia() {
        return frontera.isEmpty();
    }
}
