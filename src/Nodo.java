public class Nodo implements Comparable<Nodo> {
    private static int contadorId = 0;

    public int id;
    public int padre;     // id del nodo padre 
    public String estado;
    public String accion;
    public int costo;
    public int profundidad;
    public int heuristica;
    public int valor;         // depende de la estrategia

    public Nodo(String estado, String accion, Nodo padre, int costoPaso, String estrategia) {
        this.id = ++contadorId;
        this.estado = estado;
        this.accion = accion;
        if (padre == null) {
            this.padre = -1;
            this.costo = 0;
            this.profundidad = 0;
        } else {
            this.padre = padre.id;
            this.costo = padre.costo + costoPaso;
            this.profundidad = padre.profundidad + 1;
        }
        this.heuristica = 0;

        // Valor segun estrategia
        switch (estrategia) {
            case "BFS": this.valor = this.profundidad; break; // anchura
            case "DFS": this.valor = -this.profundidad; break; // profundidad
            case "UCS": this.valor = this.costo; break; // costo uniforme
        }
    }

    @Override
    public int compareTo(Nodo o) { // ordenacion del arbol para las estrategias
        if (this.valor != o.valor)
            return Integer.compare(this.valor, o.valor);
        return Integer.compare(this.id, o.id);
    }

}

