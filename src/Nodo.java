import java.util.HashSet;
import java.util.Set;

public class Nodo implements Comparable<Nodo> {

    public int id;
    public Nodo padre;
    public String accion;
    public String estado;
    public int costo;
    public int profundidad;
    public int heuristica;
    public int valor;

    // QUE: Constructor de Nodo
    // PORQUE: Se necesita para crear cada nodo con sus propiedades y calcular su valor segun la estrategia y heuristica
    public Nodo(int id, Nodo padre, String accion, String estado, int costo, int profundidad, int heuristica, String estrategia) {

        this.id = id;
        this.padre = padre;
        this.accion = accion;
        this.estado = estado;
        this.costo = costo;
        this.profundidad = profundidad;
        this.heuristica = heuristica;

        if (heuristica != -1) {
            // variables auxiliares para calcular la heuristica
            int h0 = 0, h1 = 0, iniFila = 12, finFila = 17, posicion_A = -1;
            Set<Character> cochesQueBloquean;
            char coche;

            for (int i = finFila; i >= iniFila; i--) {
                if (estado.charAt(i) == 'A') {
                    posicion_A = i; // guardamos el indice de la posicion A
                    break;
                }
            }

            if (posicion_A != -1) {
                h0 = finFila - posicion_A; // distancia desde el coche rojo hasta la salida

                cochesQueBloquean = new HashSet<>(); // contamos los coches que bloquean la salida (estan a la derecha del coche A)
                for (int i = posicion_A + 1; i <= finFila; i++) {
                    coche = estado.charAt(i);
                    if (coche != 'o' && coche != 'A')
                        cochesQueBloquean.add(coche);
                }
                h1 = cochesQueBloquean.size();
            }

            switch (heuristica) {
                case 0: this.heuristica = h0; break; // Distancia simple
                case 1: this.heuristica = h1; break; // Numero de coches que estorban
                case 2: this.heuristica = h0 + h1; break; // Suma de ambas
            }
        } else {
            this.heuristica = 0;
        }

        switch (estrategia) {
            case "BFS": this.valor = profundidad; break;
            case "DFS": this.valor = -profundidad; break;
            case "UCS": this.valor = costo; break;
            case "GBF": this.valor = this.heuristica; break;
            case "AStar": this.valor = costo + this.heuristica; break;
        }
    }

    // QUE: Consigue el valor de un nodo
    // PORQUE: Se necesita para saber cual estado es el que necesita segun el nodo
    public int getValor() { return valor; }

    // QUE: Consigue el id de un nodo
    // POR QUE: Se necesita para saber cual id es el que necesita segun el nodo
    public int getId() { return id; }

    // QUE: Consigue el estado del nodo
    // PORQUE: Se necesita para saber cual estado es el que necesita segun el nodo
    public String getEstado() { return estado; }

    // QUE: Compara nodos para ordenarlos en la frontera
    // PORQUE: Se necesita para mantener el orden correcto segun valor y en caso de empate usar id
    @Override
    public int compareTo(Nodo o) {
        if (this.valor != o.valor)
            return Integer.compare(this.valor, o.valor);
        return Integer.compare(this.id, o.id);
    }

    // QUE: Convierte el nodo a cadena
    // PORQUE: Formato del camino para imprimirlo al terminal del nodo solucion
    @Override
    public String toString(){
        String idPadre = (padre == null) ? "none" : Integer.toString(padre.getId()); // busco el Id del nodo padre
        return String.format("[%d,%s,%s,%s,%d,%d,%d,%d]", id, idPadre, accion, estado, costo, profundidad, heuristica, valor);
    }    
}
