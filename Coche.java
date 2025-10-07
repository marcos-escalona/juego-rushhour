public class Coche {

    private char letra;
    private int longitud, fila, columna;
    private boolean vertical; // true es vertical y false es horizontal

    public Coche(char letra, int longitud, boolean vertical, int fila, int columna) {
        this.longitud = longitud;
        this.letra = letra;
        this.vertical = vertical;
        this.fila = fila;
        this.columna = columna;
    }

    public int getLongitud() {
        return longitud;
    }

    public boolean getVertical(){
        return vertical;
    }

    public char getLetra() {
        return letra;
    }

    public int getFila(){
        return fila;
    }

    public int getColumna(){
        return columna;
    }

    public String toString(){
        return "El coche es de color "+letra+ " con longitud "+ longitud+ " y su orientacion en vertical es "+ vertical+ " en la posicion ("+fila+", "+columna+").";
    }
}