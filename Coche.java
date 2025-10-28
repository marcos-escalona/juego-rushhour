import java.util.ArrayList;

public class Coche implements Comparable<Coche>{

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

    // QUE: Agrega una posicion a la lista de posiciones del coche (fila y columna)
    // POR QUE: Se necesita para guardar todas las posiciones de un vehiculo
    public void agregarPosicion(int fila, int columna){
        int[] posicion = {fila, columna};
        posiciones.add(posicion);
    }

    // QUE: Limpia las posicones de un coche
    // POR QUE: Se necesita para actualizar las nuevas posiciones de un coche
    public void limpiarPosiciones() {
        posiciones.clear();
    }

    // QUE: Devuelve la longitud del coche
    // POR QUE: Se necesita para verificar o consultar el tamaño del vehículo
    public int getLongitud() { return longitud; }

    // QUE: Cambia la longitud del coche
    // POR QUE: Se necesita para actualizar la longitud de un vehiculo ya creado
    public void setLongitud(int longitud) { this.longitud = longitud; }

    // QUE: Indica si el coche esta orientado verticalmente devolviendo un true si es vertical y false si es horizontal
    // POR QUE: Se necesita para saber en que orientacion esta el vehiculo
    public boolean getVertical(){ return vertical; }

    // QUE: Devuelve la letra que identifica el coche
    // POR QUE: Se necesita para distiguir los vehiculos
    public char getLetra() { return letra; }
    
    // QUE: Devuelve la fila en la lista de posiciones del coche
    // POR QUE: Se necesita para saber la fila en la que esta el vehiculo
    public int getPosicionFila(int i) { return posiciones.get(i)[0]; }

    // QUE: Devuelve la columna en la lista de posiciones del coche
    // POR QUE: Se necesita para saber la columna en la que esta el vehiculo
    public int getPosicionColumna(int i) { return posiciones.get(i)[1]; }

    // QUE: Compara dos coches por su id que es la letra
    // POR QUE: Se necesita para ordenar los coches alfabeticamente 
    @Override
    public int compareTo(Coche c){
        if (this.letra < c.getLetra()) return -1;
        else if (this.letra > c.getLetra()) return 1;
        else return 0;
    }
}