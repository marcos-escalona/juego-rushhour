import java.util.PriorityQueue;

public class Frontera {

    private PriorityQueue<Nodo> lista;

    // QUE: Constructor de Frontera
    // PORQUE: Se necesita para iniciar la lista que almacenara los nodos
    public Frontera() {
        lista = new PriorityQueue<>();
    }

    // QUE: Agrega un nodo de forma ordenada segun la clase Nodo 
    // PORQUE: Se necesita para que la expansion sea correcta para cada tipo de estrategia
    public void agregarNodo(Nodo n) {
        lista.add(n);
    }

    // QUE: Extrae el primer nodo de la frontera
    // PORQUE: Se necesita para expandir el siguiente nodo segun la estrategia
    public Nodo extraerNodo() {
        return lista.poll();
    }

    // QUE: Indica si la frontera esta vacia
    // PORQUE: Se necesita para controlar el ciclo de busqueda
    public boolean estaVacia() {
        return lista.isEmpty();
    }

    public int tamano(){
        return lista.size();
    }
}
