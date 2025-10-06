import java.util.ArrayList;
import java.util.List;

public class Rushhour{
    public static void main(String [] args){

        //String accion = args[0];
        //String cadena = args[2];
        //String pregunta = null;
        String cadena = "BBJoooHoJDDMHAAooMHoKEEMIoKLFFIGGLoo";
        
        List<Coche> listaVehiculos = new ArrayList<>();
        listaVehiculos = crearVehiculos(cadena);
        listaCoches(listaVehiculos);

        /*
        int verificado = -1;
         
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
    public static int verify (String cadena, List<Coche> listaVehiculos) {
        
        if (cadena.length() != 36) return 1;  
        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) != 'o' || (cadena.charAt(i) <= 'A' && cadena.charAt(i) >= 'Z')) return 2;
        }

        boolean vehiculo_rojo = true, fila_salida = true;
        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) == 'A') {vehiculo_rojo = false; break;}
            else if (cadena.charAt(i) == 'A' && (i >= 12 && i <= 17)) {fila_salida = false; break;}
        }
        if (vehiculo_rojo) return 3;
        else if (fila_salida) return 4; 

        if (listaVehiculos.get('A').getVertical() == true) return 5;
        
        for (int i = 0; i < listaVehiculos.size(); i++)
            if (listaVehiculos.get(i).getLongitud() != 2 || listaVehiculos.get(i).getLongitud() != 3) return 6;
        

        return -1;
    }
    public static void question (String pregunta) {

    }
    public static List<Coche> crearVehiculos (String cadena){
        
        int tamano = 6;
        List<Coche> listaVehiculos = new ArrayList<>();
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

                // Si alguna letra ya se ha guardado en la clase, la salta
                for (int k = 0; k < listaVehiculos.size(); k++) {
                    Coche coche = listaVehiculos.get(k);
                    if (coche.getLetra() == letra){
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

                // Creamos el vehículo y lo agregamos a la lista
                Coche vehiculo = new Coche(letra, longitud, vertical);
                listaVehiculos.add(vehiculo);

                // Reiniciamos variables para empezar a buscar el siguiente vehiculo
                vertical = true;
                longitud = 0;
            }
        } 
        return listaVehiculos;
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
    public static void listaCoches (List<Coche> listaVehiculos){
        System.out.print("\nListado de los vehiculos. \n" );
        for (int i = 0; i < listaVehiculos.size(); i++) {
            System.out.println((i+1)+" -> "+listaVehiculos.get(i).toString());
        }
    }
}