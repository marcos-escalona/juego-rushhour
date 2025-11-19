public class Nodo implements Comparable<Nodo> {

    public int id;
    public int padre;
    public String accion;
    public String estado;
    public int costo;
    public int profundidad;
    public int heuristica;
    public int valor;

    public Nodo(int id, int padre, String accion, String estado,
                int costo, int profundidad, int heuristica,
                String estrategia) {

        this.id = id;
        this.padre = padre;
        this.accion = accion;
        this.estado = estado;
        this.costo = costo;
        this.profundidad = profundidad;
        this.heuristica = heuristica;

        switch (estrategia) {
            case "BFS": valor = profundidad; break;
            case "DFS": valor = -profundidad; break;
            case "UCS": valor = costo; break;
        }
    }

    @Override
    public int compareTo(Nodo o) {
        if (this.valor != o.valor)
            return Integer.compare(this.valor, o.valor);
        return Integer.compare(this.id, o.id);
    }

    @Override
    public String toString(){
        return String.format("[%d,%s,%s,%s,%d,%d,%d,%d]", id, (padre==-1 ? "none" : padre), accion, estado, costo, profundidad, heuristica, valor);
    }
}
