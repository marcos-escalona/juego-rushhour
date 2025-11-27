public class Nodo implements Comparable<Nodo> {

    public int id;
    public int padre;
    public String accion;
    public String estado;
    public int costo;
    public int profundidad;
    public int heuristica;
    public int valor;

    // QUE: Constructor de Nodo
    // PORQUE: Se necesita para crear cada nodo con sus propiedades y calcular su valor segun la estrategia
    public Nodo(int id, int padre, String accion, String estado, int costo, int profundidad, int heuristica, String estrategia) {

        this.id = id;
        this.padre = padre;
        this.accion = accion;
        this.estado = estado;
        this.costo = costo;
        this.profundidad = profundidad;
        this.heuristica = heuristica;

        switch (heuristica) {
            case 0:  break;
            case 1:  break;
            case 2:  break;
        }

        switch (estrategia) {
            case "BFS": valor = profundidad; break;
            case "DFS": valor = -profundidad; break;
            case "UCS": valor = costo; break;
            case "GBF": valor = heuristica; break;
            case "AStar": valor = costo + heuristica; break;
        }
    }

    public int getValor() {
        return valor;
    }

    public String getEstado() {
        return estado;
    }

    // QUE: Compara nodos para ordenarlos en la frontera
    // PORQUE: Se necesita para mantener el orden correcto segun valor y en caso de empate usar id
    @Override
    public int compareTo(Nodo o) {
        if (this.valor != o.valor)
            return Integer.compare(this.valor, o.valor);
        return Integer.compare(this.id, o.id);
    }

    // QUE: Convierte el nodo a cadena
    // PORQUE: Formato para imprimirlo al terminal del nodo solucion
    @Override
    public String toString(){
        return String.format("[%d,%s,%s,%s,%d,%d,%d,%d]", id, (padre == -1 ? "none" : padre), accion, estado, costo, profundidad, heuristica, valor);
    }    
}
