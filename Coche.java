import java.util.ArrayList;

public class Coche {

    private char letra;
    private int longitud;
    private boolean vertical; // true es vertical y false es horizontal
    private ArrayList<int[]> posiciones;

    // QUE: Constructor de la clase coche
    // PORQUE: Se necesita para crear el listado de vehiculos agregandoles a cada vehiculo la posicion, orientacion y longitud
    public Coche(char letra, int longitud, boolean vertical) {
        this.longitud = longitud;
        this.letra = letra;
        this.vertical = vertical;
        this.posiciones = new ArrayList<>(); // inicializamos la lista
    }

    public void agregarPosicion(int fila, int columna){
        int[] posicion = {fila, columna};
        posiciones.add(posicion);
    }

    // QUE: Devuelve la longitud del coche
    // POR QUE: Se necesita para verificar o consultar el tamaño del vehículo
    public int getLongitud() { return longitud; }

    public void setLongitud(int longitud) {
        this.longitud = longitud;
    }

    // QUE: Indica si el coche esta orientado verticalmente devolviendo un true si es vertical y false si es horizontal
    // POR QUE: Se necesita para saber en que orientacion esta el vehiculo
    public boolean getVertical(){ return vertical; }

    // QUE: Devuelve la letra que identifica el coche
    // POR QUE: Se necesita para distiguir los vehiculos
    public char getLetra() { return letra; }
    
    public int getPosicionFila(int i) {
        return posiciones.get(i)[0];
    }

    public int getPosicionColumna(int i) {
        return posiciones.get(i)[1];
    }

}