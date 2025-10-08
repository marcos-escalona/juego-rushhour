public class Coche {

    private char letra;
    private int longitud, fila, columna;
    private boolean vertical; // true es vertical y false es horizontal

    // QUE: Constructor de la clase coche
    // PORQUE: Se necesita para crear el listado de vehiculos agregandoles a cada vehiculo la posicion, orientacion y longitud
    public Coche(char letra, int longitud, boolean vertical, int fila, int columna) {
        this.longitud = longitud;
        this.letra = letra;
        this.vertical = vertical;
        this.fila = fila;
        this.columna = columna;
    }

    // QUE: Devuelve la longitud del coche
    // POR QUE: Se necesita para verificar o consultar el tamaño del vehículo
    public int getLongitud() {
        return longitud;
    }

    // QUE: Indica si el coche esta orientado verticalmente devolviendo un true si es vertical y false si es horizontal
    // POR QUE: Se necesita para saber en que orientacion esta el vehiculo
    public boolean getVertical(){
        return vertical;
    }

    // QUE: Devuelve la letra que identifica el coche
    // POR QUE: Se necesita para distiguir los vehiculos
    public char getLetra() {
        return letra;
    }

    // QUE: Devuelve la fila de la posicion del coche
    // POR QUE: Se necesita para ubicar en que fila esta el coche en el tablero
    public int getFila(){
        return fila;
    }

    // QUE: Devuelve la columna de la posicion del coche
    // POR QUE: Se necesita para ubicar en que columna esta el coche en el tablero
    public int getColumna(){
        return columna;
    }
}