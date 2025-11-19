import java.util.LinkedList;

public class Frontera {

    private LinkedList<Nodo> lista;

    public Frontera() {
        lista = new LinkedList<>();
    }

    // Agrega un nodo de forma ordenada segun Nodo.compareTo()
    public void agregarNodo(Nodo n) {
        int i = 0;
        while (i < lista.size() && lista.get(i).compareTo(n) <= 0) {
            i++;
        }
        lista.add(i, n);
    }

    // Extrae el primer nodo 
    public Nodo extraerNodo() {
        return lista.removeFirst();
    }

    public boolean estaVacia() {
        return lista.isEmpty();
    }

    public int tamano() {
        return lista.size();
    }

    // Solo para UCS: si el nodo ya esta, lo reemplaza si tiene menor coste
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

    @Override
    public String toString() {
        String salida = "Frontera (" + lista.size() + " nodos):\n";

        for (Nodo n : lista)
            salida = salida + "  " + n.toString() + "\n";

        return salida;
    }
}
