import java.util.ArrayList;
import java.util.List;
public class Rushhour{
    public static void main(String [] args){

        if (args.length < 3 || !args[1].equals("-s")) {
            System.out.println("Tienes que usar la estructura de este comando: java -jar rushhour.jar <accion> -s <cadena> [<pregunta> <complemento>]");
            return;
        }

        String accion = args[0];
        String cadena = args[2];
        
        switch (accion) {
            case "verify":
                int verificado = verify(cadena);
                System.out.println(verificado);
                break;
            case "question":
                if (args.length < 4){
                    System.out.println("Faltan argumentos para realizar la pregunta");
                    return;
                }
                String pregunta = args[3];
                String complemento = null;
                if (args.length == 5) complemento = args[4];
                question(cadena, pregunta, complemento);
                break;
            default:
                System.out.println("Debes de poner en el comando la accion verify o question");
                break;
        }
    }
    public static int verify (String cadena) {
        
        if (cadena.length() != 36) return 1;  

        List<Coche> listaPosicionesCoche = new ArrayList<>();
        listaPosicionesCoche = crearVehiculos(cadena);
        
        for (int i = 0; i < cadena.length(); i++)
            if (!((cadena.charAt(i) >= 'A' && cadena.charAt(i) <= 'Z') || cadena.charAt(i) == 'o')) return 2;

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
    public static void question (String cadena, String pregunta, String complemento) {
        
        if (cadena.length() != 36) {
            System.out.println("La cadena tiene que tener 36 caracteres para realizar el question");
            return;
        }
        List<Coche> listaPosicionesCoche = new ArrayList<>();
        listaPosicionesCoche = crearVehiculos(cadena);

        switch (pregunta) {
            case "--whereis":
                if (complemento == null || complemento.length() != 1){
                    System.out.println("Complemento invalido para la pregunta --whereis");
                    return;
                }
                boolean posicion = false;
                for (int i = 0; i < listaPosicionesCoche.size(); i++)
                    if (listaPosicionesCoche.get(i).getLetra() == complemento.charAt(0)) {
                        System.out.print("("+listaPosicionesCoche.get(i).getFila()+", "+listaPosicionesCoche.get(i).getColumna()+")");
                        posicion = true;
                    }
                if (!posicion) System.out.println("El vehiculo proporcionado no esta en la cadena");
                break;

            case "--what":
                if (complemento == null){
                    System.out.println("Complemento invalido para la pregunta --what. Utiliza este formato: f,c");
                    return;
                }
                try{
                    // desglosamos el complemento para poder trabajar con la fila y columna que esta pidiendo, para luego buscarla e imprimir su letra posicionada
                    String[] desglosar = complemento.split(",");
                    int f = Integer.parseInt(desglosar[0]);
                    int c = Integer.parseInt(desglosar[1]);
                    boolean esVacio = true;

                    if (f < 0 || f > 5 || c < 0 || c > 5) {
                        System.out.println("Fila o columna fuera de rango. El rango esta entre [0,5]");
                        return;
                    }
                    for (int i = 0; i < listaPosicionesCoche.size(); i++){
                        if(listaPosicionesCoche.get(i).getFila() == f && listaPosicionesCoche.get(i).getColumna() == c){
                            System.out.println(listaPosicionesCoche.get(i).getLetra());
                            return;
                        }
                    }
                    if (esVacio) System.out.println("o");
                } catch (Exception e){
                    System.out.println("Coordenadas en la fila o columna invalidas. El intervalo entero adecuado es: [0,5] tanto f como c");
                }
                break;

            case "--size":
                if (complemento == null || complemento.length() != 1){
                    System.out.println("Complemento invalido para la pregunta --size");
                    return;
                }
                
                for (int i = 0; i < listaPosicionesCoche.size(); i++){
                    if (listaPosicionesCoche.get(i).getLetra() == complemento.charAt(0)){
                        System.out.println(listaPosicionesCoche.get(i).getLongitud());
                        return;
                    }
                }
                System.out.println("Vehiculo no esta en la cadena");
                break;

            case "--howmany":
                int cont = 0;
                for(int i = 0; i < listaPosicionesCoche.size(); i++)
                    if (i == 0 || listaPosicionesCoche.get(i).getLetra() != listaPosicionesCoche.get(i-1).getLetra()) cont++;
                System.out.println(cont);
                break;

            default:
                System.out.println("Pregunta no valida. Usa --whereis, --what, --size o --howmany");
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
                } else longitud = 1; // guarda vehiculos de longitud 1, para capturarlo en el verify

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
}