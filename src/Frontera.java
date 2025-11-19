import java.util.LinkedList;

public class Frontera {

    private LinkedList<Nodo> lista;

    // QUE: Constructor de Frontera
    // PORQUE: Se necesita para iniciar la lista que almacenara los nodos
    public Frontera() {
        lista = new LinkedList<>();
    }

    // QUE: Agrega un nodo de forma ordenada segun la clase Nodo 
    // PORQUE: Se necesita para que la expansion sea correcta para cada tipo de estrategia
    public void agregarNodo(Nodo n) {
        int i = 0;
        while (i < lista.size() && lista.get(i).compareTo(n) <= 0) {
            i++;
        }
        lista.add(i, n);
    }

    // QUE: Extrae el primer nodo de la frontera
    // PORQUE: Se necesita para expandir el siguiente nodo segun la estrategia
    public Nodo extraerNodo() {
        return lista.removeFirst();
    }

    // QUE: Indica si la frontera esta vacia
    // PORQUE: Se necesita para controlar el ciclo de busqueda
    public boolean estaVacia() {
        return lista.isEmpty();
    }

    // QUE: Se usa en UCS, actualiza el nodo si se encuentra uno mejor con menor coste
    // PORQUE: Se necesita para mantener el costo minimo en la frontera
    public void actualizarSiMejor(Nodo n) {
        for (int i = 0; i < lista.size(); i++) {
            Nodo f = lista.get(i);
            if (f.estado.equals(n.estado)) {
                if (n.costo < f.costo) {
                    lista.remove(i);
                    agregarNodo(n); // lo reinserta ordenadamente
                }
                return; // si estaba igual o peor, no hace nada
            }
        }
        // si no estaba en la frontera, lo agrega
        agregarNodo(n);
    }
}
