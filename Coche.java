public class Coche {

    private char letra;
    private int longitud;
    private boolean vertical; // true es vertical y false es horizontal

    public Coche(char letra, int longitud, boolean vertical) {
        this.longitud = longitud;
        this.letra = letra;
        this.vertical = vertical;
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

    public String toString(){
        return "El coche es de color "+letra+ " con longitud "+ longitud+ " y su orientacion en vertical es "+ vertical;
    }
}