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
    public static int verify (String cadena) {
        int verificado = -1;
        
        if (cadena.length() != 36) return verificado = 1;
        for (int i = 0; i < cadena.length(); i++){
            
        }
        return verificado;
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
        boolean vertical = true;
        int longitud = 1;

        for (int i=0; i<tamano; i++){
            for(int j=0; j<tamano; j++){
                letra = tablero[i][j];

                if(letra == 'o') continue; // contains(letra) 

                // Buscamos si el vehiculo es horizontal
                if (letra == tablero[i][j+1] && (tamano > j+1)){
                    vertical = false;

                    while (letra == tablero[i][j]){
                        longitud++;
                        j++;
                    }
                    
                } else { // el vehiculo es vertical
                    while (tablero[i+1][j] == letra && (tamano > i+1)) {
                        longitud++;
                        i++;
                    }
                    i = i - longitud + 1; // dejamos en la misma posicion en la que estaba la i
                }

                // Creamos el vehículo y lo agregamos a la lista
                Coche vehiculo = new Coche(letra, longitud, vertical);
                listaVehiculos.add(vehiculo);

                // Reiniciamos variables para empezar a buscar el siguiente vehiculo
                vertical = true;
                longitud = 1;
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
        for (int i = 0; i < listaVehiculos.size(); i++) {
            System.out.println(listaVehiculos.get(i));
        }
    }
}