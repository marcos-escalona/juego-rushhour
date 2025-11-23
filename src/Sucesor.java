import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sucesor {
    private String movimiento; 
    private String nuevoEstado;
    private int coste;

    public Sucesor(String movimiento, String nuevoEstado, int coste) {
        this.movimiento = movimiento;
        this.nuevoEstado = nuevoEstado;
        this.coste = coste;
    }

    public Sucesor(){}

    public String getMovimiento() {
        return movimiento;
    }

    public String getNuevoEstado() {
        return nuevoEstado;
    }

    public int getCoste() {
        return coste;
    }

    // QUE: Lista de posibles estados validos, desde el estado inicial que es la cadena
    // POR QUE: Se necesita para calcular los sucesores del problema. Los movimientos posibles de los vehiculos
    public List<Sucesor> obtenerSucesores(String cadena) {
        
        List<Sucesor> nuevosEstados = new ArrayList<>();
        List<Coche> listaPosicionesCoche = Rushhour.crearVehiculos(cadena);
        Collections.sort(listaPosicionesCoche); // ordenar de forma alfabetica la lista de vehiculos

        for (Coche coche : listaPosicionesCoche) {
            // Generar movimientos con direccion positiva (derecha y arriba)
            generarMovimientos(nuevosEstados, coche, cadena,true, '+'); 

            // Generar movimientos con direccion negativa (izquierda y abajo)
            generarMovimientos(nuevosEstados, coche, cadena, false,'-');
        }
        return nuevosEstados;
    }

    public void generarMovimientos(List<Sucesor> nuevosEstados, Coche coche, String cadenaOriginal, boolean esPositivo, char signo) {
        
        int tamano = Rushhour.tamano;
        int fila = coche.getPosicionFila(0);
        int columna = coche.getPosicionColumna(0);
        int longitud = coche.getLongitud();
        char letra = coche.getLetra();

        int pasos = 1;
        boolean tableroCreado = false;
        char[][] tableroTemporal = null;
        char[][] tableroOriginal = Rushhour.crearTablero(cadenaOriginal);
        int rellenarCelda, vaciarCelda;
        String nuevaCadena;
        Sucesor suc;

        while (true) { // busca todos los movimientos de un vehiculo 
            if (coche.getVertical()) { // Movimiento Vertical
                if (esPositivo) { // Arriba (+)
                    rellenarCelda = fila - pasos;
                    vaciarCelda = fila + longitud - pasos;
                    if (rellenarCelda < 0 || tableroOriginal[rellenarCelda][columna] != 'o') break;
                } else { // Abajo (-)
                    rellenarCelda = fila + longitud + pasos -1;
                    vaciarCelda = fila + pasos - 1;
                    if (rellenarCelda >= tamano || tableroOriginal[rellenarCelda][columna] != 'o') break;
                }
            } else { // Movimiento Horizontal
                if (esPositivo) { // Derecha (+)
                    rellenarCelda = columna + longitud + pasos -1;
                    vaciarCelda = columna + pasos - 1;
                    if (rellenarCelda >= tamano || tableroOriginal[fila][rellenarCelda] != 'o') break;
                } else { // Izquierda (-)
                    rellenarCelda = columna - pasos;
                    vaciarCelda = columna + longitud - pasos;
                    if (rellenarCelda < 0 || tableroOriginal[fila][rellenarCelda] != 'o') break;
                }
            }
            
            if (!tableroCreado) { // creamos una copia del tablero para no modificar el original
                tableroTemporal = Rushhour.crearTablero(cadenaOriginal);
                tableroCreado = true;
            }
            
            // realizamos el movimiento del tablero
            if (!coche.getVertical()) { // Horizontal
                tableroTemporal[fila][vaciarCelda] = 'o';     
                tableroTemporal[fila][rellenarCelda] = letra;  
            } else { // Vertical
                tableroTemporal[vaciarCelda][columna] = 'o';  
                tableroTemporal[rellenarCelda][columna] = letra;
            }
            
            // guardamos en la lista el nuevo sucesor del vehiculo
            movimiento = letra + String.valueOf(signo) + pasos;
            nuevaCadena = Rushhour.convertirTablero(tableroTemporal);
            suc = new Sucesor(movimiento, nuevaCadena, tamano-pasos);
            nuevosEstados.add(suc);

            pasos++;
        }
    }

    @Override
    public String toString() {
        return movimiento + "," + nuevoEstado + "," + coste;
    }
}
