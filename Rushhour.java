import java.util.ArrayList;
import java.util.List;
public class Rushhour{
    public static void main(String [] args){

        // String accion = args[0];
        // String cadena = args[2];
        // String pregunta = null;
        String cadena = "BBJoooHoJDDMHAAooMHoKEEMIoKoFFIGGKKo";
        
        List<Coche> listaPosicionesCoche = new ArrayList<>();
        listaPosicionesCoche = crearVehiculos(cadena);
        listaCoches(listaPosicionesCoche);

        
        int verificado = verify(cadena, listaPosicionesCoche);
        System.out.println("\n"+verificado);
        
        /*
        if("verify" == accion){
            verificado = verify(cadena);
            System.out.println(verificado);
        } else if ("question" == accion){
            pregunta = args[3];
            question(pregunta);
        }else {
            System.out.println("Debes de poner en el comando la accion verify o question");
        }*/
    }
    public static int verify (String cadena, List<Coche> listaPosicionesCoche) {
        
        if (cadena.length() != 36) return 1;  
        for (int i = 0; i < cadena.length(); i++)
            if (!((cadena.charAt(i) >= 'A' && cadena.charAt(i) <= 'Z') || cadena.charAt(i) == 'o')) return 2; // optimizar

        boolean vehiculo_rojo = false, fila_salida = false;
        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) == 'A') {
                vehiculo_rojo = true;
                if (i >= 12 && i <= 17) fila_salida = true;
            }
        }
        if (!vehiculo_rojo) return 3;
        else if (!fila_salida) return 4;
        
        for (int i = 0; i < listaPosicionesCoche.size(); i++){
            if (listaPosicionesCoche.get(i).getVertical() == true && listaPosicionesCoche.get(i).getLetra() == 'A') return 5;
            else if (listaPosicionesCoche.get(i).getLongitud() != 2 && listaPosicionesCoche.get(i).getLongitud() != 3) return 6;
        }

        List<Coche> listaVehiculos = new ArrayList<>();
        for(int i = 0; i < listaPosicionesCoche.size(); i++)
            if (i == 0 || listaPosicionesCoche.get(i).getLetra() != listaPosicionesCoche.get(i-1).getLetra()) listaVehiculos.add(listaPosicionesCoche.get(i));

        for (int i = 0; i < listaVehiculos.size(); i++){
            for (int j = 0; j < listaVehiculos.size(); j++){
                if (listaVehiculos.get(i).getLetra() == listaVehiculos.get(j).getLetra() && i != j) return 7;
            }
        }
        
        return 0;
    }
    public static void question (String pregunta) {
        switch (pregunta) {
            case "--whereis":

                break;
            case "--what":
                break;
            case "--size":
                break;
            case "--howmany":
                break;
        }
    }
    public static List<Coche> crearVehiculos (String cadena){
        
        int tamano = 6;
        List<Coche> listaPosicionesCoche = new ArrayList<>();
        char [][] tablero = new char [tamano][tamano];
        
        // Empieza desde la fila 0 a 5 y cuando llega a 6%6 aumenta la columna
        for (int i = 0; i < cadena.length(); i++)
            tablero[i/tamano][i%tamano] = cadena.charAt(i);
        
        imprimirMatriz(tablero);
        // Inicializamos las variables
        char letra;
        boolean vertical = true, guardado;
        int longitud = 0;

        for (int i=0; i<tamano; i++){
            for(int j=0; j<tamano; j++){
                letra = tablero[i][j];
                guardado = false; 

                // Si alguna posicion ya se ha guardado en la clase, la salta
                for (int k = 0; k < listaPosicionesCoche.size(); k++) {
                    Coche coche = listaPosicionesCoche.get(k);
                    if (coche.getFila() == i && coche.getColumna() == j){
                        guardado = true;
                        break;
                    }
                }
                
                if(letra == 'o' || guardado == true) continue;

                // Buscamos si el vehiculo es horizontal
                if ((j+1 < tamano) && letra == tablero[i][j+1]){
                    vertical = false;
                    
                    while ((j < tamano) && tablero[i][j] == letra){
                        longitud++;
                        j++;
                    }
                    j = j - longitud;
                } else if ((i+1 < tamano) && letra == tablero[i+1][j]) { // el vehiculo es vertical
                    
                    while ((i < tamano) && tablero[i][j] == letra) {
                        longitud++;
                        i++;
                    }
                    i = i - longitud; // dejamos en la misma posicion en la que estaba la i
                }

                // Creamos el vehículo junto con su posicion y lo agregamos a la lista
                for (int k = 0; k < longitud; k++){
                    if(vertical){
                        Coche vehiculo = new Coche(letra, longitud, vertical, k+i, j);
                        listaPosicionesCoche.add(vehiculo);
                    }else{
                        Coche vehiculo = new Coche(letra, longitud, vertical, i, k+j);
                        listaPosicionesCoche.add(vehiculo);
                    }
                }
                // Reiniciamos variables para empezar a buscar el siguiente vehiculo
                vertical = true;
                longitud = 0;
            }
        } 
        return listaPosicionesCoche;
    }
    public static void imprimirMatriz (char [][]tablero){
        System.out.println("Ejemplo propuesto: ");
        for (int i=0; i < tablero.length; i++ ) {
            for (int j=0; j < tablero[i].length; j++){
                System.out.print(tablero[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void listaCoches (List<Coche> listaPosicionesCoche){
        System.out.print("\nListado de los vehiculos. \n" );
        for (int i = 0; i < listaPosicionesCoche.size(); i++) {
            System.out.println((i+1)+" -> "+listaPosicionesCoche.get(i).toString());
        }
    }
}