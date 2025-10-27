import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Rushhour{
    // QUE: Metodo principal donde recibe los argumentos del programa del terminal y ejecuta la accion solicitada (verify o question)
    // PORQUE: se necesita para ejecutar el comando del terminal
    public static void main(String [] args){
        // excepcion por si no se ha escrito bien el comando
        if (args.length < 3 || !args[1].equals("-s")) {
            System.out.println("Tienes que usar la estructura de este comando: java -jar rushhour.jar <accion> -s <cadena> [<pregunta> <complemento>]");
            return;
        }

        String accion = args[0];
        String cadena = args[2]; // Esta cadena es el Estado Incial, donde si aparecen mas cadenas son nuevos Estados

        // acciones que ejecuta el codigo (verify o question)
        switch (accion) {
            case "verify":
                int verificado = verify(cadena);
                System.out.println(verificado);
                break;

            case "question":
                if (args.length < 4){ // excepcion de falta de argumentos
                    System.out.println("Faltan argumentos para realizar la pregunta");
                    return;
                }
                String pregunta = args[3];
                String complemento = null;

                if (args.length == 5) complemento = args[4];

                question(cadena, pregunta, complemento);
                break;
            
            case "successors":
                // rushhour successors -s IBBoooIoooDDJoAAooJoKEEMooKooMGGHHHM
                List<String> nuevosEstados = sucesores(cadena);  
                for (int i = 0; i < nuevosEstados.size(); i++)
                    System.out.println("["+nuevosEstados.get(i)+"]");
                break;
            default:
                System.out.println("Debes de poner en el comando la accion verify o question o sucessors");
                break;
        }
    }
    
    // QUE: Verifica si la cadena propuesta no tiene errores, devolviendo un entero para indicar el tipo de error
    // PORQUE: se necesita para saber si la cadena sigue las reglas del juego 
    public static int verify (String cadena) {
        
        if (cadena.length() != 36) return 1;  // Si el tamaño del string no se corresponde con un nivel de 6x6

        // crea una lista de vehiculos
        List<Coche> listaPosicionesCoche = crearVehiculos(cadena);
        
        for (int i = 0; i < cadena.length(); i++) // Si la cadena contiene caracteres invalidos
            if (!((cadena.charAt(i) >= 'A' && cadena.charAt(i) <= 'Z') || cadena.charAt(i) == 'o')) return 2;

        // si no esta el vehiculo rojo (error 3) y ademas no esta en la fila de salida (error 4)
        boolean vehiculo_rojo = false, fila_salida = false;
        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) == 'A') {
                vehiculo_rojo = true;
                if (i >= 12 && i <= 17) fila_salida = true;
            }
        }
        if (!vehiculo_rojo) return 3;
        else if (!fila_salida) return 4;
        
        // Si el vehiculo rojo esta verticalmente (error 5) y ademas los vehiculos no tienen longitud 2 o 3 (error 6)
        for (int i = 0; i < listaPosicionesCoche.size(); i++){
            if (listaPosicionesCoche.get(i).getVertical() == true && listaPosicionesCoche.get(i).getLetra() == 'A') return 5;
            else if (listaPosicionesCoche.get(i).getLongitud() != 2 && listaPosicionesCoche.get(i).getLongitud() != 3) return 6;
        }

        // lista de vehiculos unicos y si se duplica alguno salta error 7
        for (int i = 0; i < listaPosicionesCoche.size(); i++){
            for (int j = i+1; j < listaPosicionesCoche.size(); j++)
                if (listaPosicionesCoche.get(i).getLetra() == listaPosicionesCoche.get(j).getLetra()) return 7;
        }

        return 0;
    }
    
    // QUE: Hace algunas preguntas de la cadena solicitada como cantidad de vehiculos, tamano, buscar el contenido de una posicion y ubicar un vehiculo
    // PORQUE: Se necesita para conseguir informacion sobre la cadena sin necesidad de hacerlo manualmente
    public static void question (String cadena, String pregunta, String complemento) {

        // creamos la lista de vehiculos
        List<Coche> listaPosicionesCoche = crearVehiculos(cadena);

        // buscamos que informacion se pide
        switch (pregunta) {
            // busca las posiciones de un vehiculo solcitado y si no esta, lo comunica por el pantalla
            case "--whereis":
                // excepcion si falta el vehiculo a buscar o esta mal construido
                if (complemento == null || complemento.length() != 1){
                    System.out.println("Complemento invalido para la pregunta --whereis");
                    return;
                }
                
                for (int i = 0; i < listaPosicionesCoche.size(); i++){
                    Coche coche = listaPosicionesCoche.get(i);
                    if (coche.getLetra() == complemento.charAt(0)) {
                        for(int j=0; j<(coche.getLongitud()); j++)
                            System.out.print("("+coche.getPosicionFila(j)+", "+coche.getPosicionColumna(j)+")");
                        return;
                    }
                }
                System.out.println("El vehiculo proporcionado no esta en la cadena");
                break;

            case "--what": // busca un vehiculo en una posicion en especifico
                // excepcion si falta la posicion del vehiculo requerida
                if (complemento == null){
                    System.out.println("Complemento invalido para la pregunta --what. Utiliza este formato: f,c");
                    return;
                }
                // excepcion por si no aparecen numeros enteros
                try{
                    // desglosamos el complemento para poder trabajar con la fila y columna que esta pidiendo, para luego buscarla e imprimir su letra posicionada
                    String[] desglosar = complemento.split(",");
                    int fila = Integer.parseInt(desglosar[0]);
                    int columna = Integer.parseInt(desglosar[1]);

                    if (fila < 0 || fila > 5 || columna < 0 || columna > 5) { // excepcion de rangos de f y c
                        System.out.println("Fila o columna fuera de rango. El rango esta entre [0,5]");
                        return;
                    }
                    for (int i = 0; i < listaPosicionesCoche.size(); i++){
                        Coche coche = listaPosicionesCoche.get(i);
                        for(int j=0; j<coche.getLongitud(); j++) {
                            if (coche.getPosicionFila(j) == fila && coche.getPosicionColumna(j) == columna){
                                System.out.println(coche.getLetra());
                                return;
                            }
                        }
                    }
                    System.out.println("o");
                } catch (NumberFormatException e){
                    System.out.println("Coordenadas en la fila o columna invalidas. El intervalo entero adecuado es: [0,5] tanto f como c");
                }
                break;

                // busca un vehiculo e indica que longitud tiene y si no esta, lo comunica por el pantalla
            case "--size":
                // excepcion si falta el vehiculo a buscar o esta mal construido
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
            
            // devuelve la cantidad total de vehiculos
            case "--howmany":
                System.out.println(listaPosicionesCoche.size());
                break;
            
            // devuelve si el nivel es objetivo o no
            case "--goal":
                boolean nivelObjetivo = EstadoObjetivo(cadena);
                if (nivelObjetivo)
                    System.out.println("TRUE");
                else 
                    System.out.println("FALSE");
                break;

            case "--move":
                if (complemento == null){
                    System.out.println("Complemento invalido para la pregunta --move. Utiliza este formato: mov1,mov2,...");
                    return;
                }
                
                String[] desglosar = complemento.split(",");
                String estadoActual = cadena;

                for (int i=0; i<desglosar.length; i++)
                    estadoActual = AplicaMovimiento(estadoActual, desglosar[i], listaPosicionesCoche);
                
                System.out.println(estadoActual);
                break;

            default:
                System.out.println("Pregunta no valida. Usa --whereis, --what, --size, --howmany, --goal o --move");
                break;
        }
    }

    // QUE: 
    // POR QUE: 
    public static String AplicaMovimiento (String cadena, String movimiento, List<Coche> listaPoscionesCoche){
        
        int tamano = 6; // metodo llamado crearTablero para no repetir codigo
        char [][] tablero = new char [tamano][tamano];

        // Empieza desde la fila 0 a 5 y cuando llega a 6%6 aumenta la columna, convierte la cadena en tablero
        for (int i = 0; i < cadena.length(); i++)
            tablero[i/tamano][i%tamano] = cadena.charAt(i);  
            
        String[] desglosar = movimiento.split("\\+|\\-");
        char letra = desglosar[0].charAt(0);
        int pasos = Integer.parseInt(desglosar[1]);
        Coche coche;

        for(int i=0; i<listaPoscionesCoche.size(); i++){
            if(listaPoscionesCoche.get(i).getLetra() == letra){
                coche = listaPoscionesCoche.get(i);
                int fila = coche.getPosicionFila(0);
                int columna = coche.getPosicionColumna(0);
                int longitud = coche.getLongitud();
                boolean vertical = listaPoscionesCoche.get(i).getVertical();
                int nuevaColumna=columna, nuevaFila=fila;

                if(movimiento.contains("+") && !vertical){ // movimiento a la derecha
                    for (int p = 1; p <= pasos; p++) {
                        tablero[fila][columna + p -1] = 'o'; 
                        tablero[fila][columna + longitud + p -1] = letra;
                    }
                    nuevaColumna = columna + pasos;
                }else if (movimiento.contains("+") && vertical){ // movimiento abajo
                    for (int p = 1; p <= pasos; p++) {
                        tablero[fila + p - 1][columna] = 'o';
                        tablero[fila + longitud + p -1][columna] = letra;
                    }
                    nuevaFila = fila + pasos;
                }else if (movimiento.contains("-") && !vertical){ // movimiento a la izquierda
                    for (int p = 1; p <= pasos; p++) {
                        tablero[fila][columna+longitud-p] = 'o'; 
                        tablero[fila][columna-p] = letra; 
                    }
                    nuevaColumna = columna - pasos;
                } else { // movimiento arriba
                    for (int p = 1; p <= pasos; p++) {
                        tablero[fila + p + 1][columna] = 'o';
                        tablero[fila + p - longitud +1][columna] = letra; 
                    }
                    nuevaFila = fila - pasos;
                }
                // actualizar las posiciones del coche
                coche.limpiarPosiciones();
                for(int j=0; j<longitud; j++){
                    if(!vertical)  
                        coche.agregarPosicion(nuevaFila, nuevaColumna +j);
                    else 
                        coche.agregarPosicion(nuevaFila+j, nuevaColumna);
                }

                String EstadoActual = convertirTablero(tablero);
                return EstadoActual;
            }
        }
        return "No se ha encontrado el vehiculo: "+ letra;
    }
    
    // QUE: Crea una lista de los vehiculos de la cadena agregandoles longitud, posicion y orientacion a cada uno de ellos
    // PORQUE: Se necesita tener una lista de vehiculos para poder capturar los errores con el metodo verify o buscar informacion de ellos con el metodo question
    public static List<Coche> crearVehiculos (String cadena){       
        int tamano = 6;
        List<Coche> listaPosicionesCoche = new ArrayList<>();
        char [][] tablero = new char [tamano][tamano];
        boolean [][] visitado = new boolean[tamano][tamano];

        // Empieza desde la fila 0 a 5 y cuando llega a 6%6 aumenta la columna
        for (int i = 0; i < cadena.length(); i++)
            tablero[i/tamano][i%tamano] = cadena.charAt(i);
    
        // Inicializamos las variables
        Coche coche;
        char letra;
        boolean vertical = true;
        int longitud = 1;

        for (int i=0; i<tamano; i++){
            for(int j=0; j<tamano; j++){
                letra = tablero[i][j];
                
                if(letra == 'o' || visitado[i][j]) continue;
                
                // Buscamos si el vehiculo es horizontal
                if ((j+1 < tamano) && letra == tablero[i][j+1]){
                    vertical = false;
                    coche = new Coche(letra, 0, vertical);
                    coche.agregarPosicion(i, j);
                    visitado[i][j] = true;

                    while ((j+1 < tamano) && tablero[i][j+1] == letra){ // el visitado creo que sobra
                        coche.agregarPosicion(i, j+1);
                        visitado[i][j+1] = true;
                        longitud++;
                        j++;
                    }
                    j = j - (longitud - 1); // ponemos en la posicion tablero en la que estaba la j
                } else if ((i+1 < tamano) && letra == tablero[i+1][j]) { // el vehiculo es vertical
                    
                    coche = new Coche(letra, 0, vertical);
                    coche.agregarPosicion(i, j);
                    visitado[i][j] = true;

                    while ((i+1 < tamano) && tablero[i+1][j] == letra) {
                        coche.agregarPosicion(i+1, j);
                        visitado[i+1][j] = true;
                        longitud++;
                        i++;
                    }
                    i = i - (longitud - 1); // dejamos en la misma posicion en la que estaba la i
                } else {
                    // Vehículo de longitud 1
                    coche = new Coche(letra, 1, false); // orientación arbitraria para un coche de tamaño 1
                    coche.agregarPosicion(i, j);   
                    visitado[i][j] = true;
                }
                
                coche.setLongitud(longitud);
                listaPosicionesCoche.add(coche);

                // Reiniciamos variables para empezar a buscar el siguiente vehiculo 
                vertical = true; 
                longitud = 1;
            }
        } 
        return listaPosicionesCoche;
    }

    // QUE: Lista de posibles estados validos, desde el estado inicial que es la cadena
    // POR QUE: Se necesita para calcular los sucesores del problema. Los movimientos posibles de los vehiculos
    public static List<String> sucesores (String cadena){
        List<String> nuevosEstados = new ArrayList<>();
        List<Coche> listaPosicionesCoche = crearVehiculos(cadena);
        Collections.sort(listaPosicionesCoche); // ordenar de forma alfabetica la lista de vehiculos

        int tamano = 6;
        char [][] tablero = crearTablero(cadena, tamano);

        Coche coche;
        for(int i=0; i<listaPosicionesCoche.size(); i++){
            // Posicion inicial del coche, junto con sus datos
            coche = listaPosicionesCoche.get(i);
            int fila = coche.getPosicionFila(0);
            int columna = coche.getPosicionColumna(0);
            int longitud = coche.getLongitud();
            char letra = coche.getLetra();

            // Coche en horizontal
            if (!coche.getVertical()){  
                // mover a la derecha el coche          
                moverDerecha(tablero, cadena, nuevosEstados, tamano, fila, columna, longitud, letra);
                // Mover a la izquierda el coche
                moverIzquierda(tablero, cadena, nuevosEstados, tamano, fila, columna, longitud, letra);
            } else { // Coche en vertical      
                // mover el coche hacia abajo        
                moverAbajo(tablero, cadena, nuevosEstados, tamano, fila, columna, longitud, letra);
                // mover hacia arriba
                moverArriba(tablero, cadena, nuevosEstados, tamano, fila, columna, longitud, letra);    
            }
        }
        return nuevosEstados;
    }

    public static void moverDerecha(char[][] tablero, String cadena, List<String> nuevosEstados, int tamano,
                                    int fila, int columna, int longitud, char letra) {
        int pasos = 1;
        boolean tableroCreado = false;
        
        String movimiento;
        char [][] tableroTemporal=null;

        while (columna + longitud + pasos - 1 < tamano && tablero[fila][columna + longitud + pasos - 1] == 'o') {
            if (!tableroCreado) {
                tableroTemporal = crearTablero(cadena, tamano);
                tableroCreado = true;
            }

            tableroTemporal[fila][columna + pasos -1] = 'o'; // vacía la celda de la izquierda
            tableroTemporal[fila][columna + longitud + pasos -1] = letra; // agrega la posicion nueva del coche

            movimiento = letra+"+"+pasos;
            String nuevaCadena = convertirTablero(tableroTemporal);
            nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultmio dato

            pasos++;
        }
    }

    public static void moverIzquierda(char[][] tablero, String cadena, List<String> nuevosEstados, int tamano,
                                    int fila, int columna, int longitud, char letra) {
        int pasos = 1;
        boolean tableroCreado = false;
        
        String movimiento;
        char [][] tableroTemporal=null;

        while (columna - pasos >= 0 && tablero[fila][columna - pasos] == 'o') {
            if (!tableroCreado) {
                tableroTemporal = crearTablero(cadena, tamano);
                tableroCreado = true;
            }

            tableroTemporal[fila][columna+longitud-pasos] = 'o'; // vacia la celda de la derecha
            tableroTemporal[fila][columna-pasos] = letra; // agrega la posicion nueva del coche

            movimiento = letra+"-"+pasos;
            String nuevaCadena = convertirTablero(tableroTemporal);
            nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultimo dato

            pasos++;
        }
    }

    public static void moverAbajo(char[][] tablero, String cadena, List<String> nuevosEstados, int tamano,
                                int fila, int columna, int longitud, char letra) {
        int pasos = 1;
        boolean tableroCreado = false;
        
        String movimiento;
        char [][] tableroTemporal=null;

        while (fila + longitud + pasos - 1 < tamano && tablero[fila + longitud + pasos - 1][columna] == 'o') {
            if (!tableroCreado) {
                tableroTemporal = crearTablero(cadena, tamano);
                tableroCreado = true;
            }

            tableroTemporal[fila + pasos - 1][columna] = 'o';
            tableroTemporal[fila + longitud + pasos -1][columna] = letra; // ocupa la posicion nueva del coche

            movimiento = letra+"-"+pasos;
            String nuevaCadena = convertirTablero(tableroTemporal);
            nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultmio dato

            pasos++;
        }
    }

    public static void moverArriba(char[][] tablero, String cadena, List<String> nuevosEstados, int tamano,
                                    int fila, int columna, int longitud, char letra) {
        int pasos = 1;
        boolean tableroCreado = false;
        
        String movimiento;
        char [][] tableroTemporal=null;

        while (fila + pasos - longitud + 1 >= 0 && tablero[fila + pasos - longitud + 1][columna] == 'o') {
            if (!tableroCreado) {
                tableroTemporal = crearTablero(cadena, tamano);
                tableroCreado = true;
            }

            tableroTemporal[fila + pasos + 1][columna] = 'o';
            tableroTemporal[fila + pasos - longitud +1][columna] = letra; // ocupa la posicion nueva del coche

            movimiento = letra+"+"+pasos;
            String nuevaCadena = convertirTablero(tableroTemporal);
            nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultimo dato

            pasos++;
        }
    }

    // QUE: Convierte la matriz de caracteres del tablero en una cadena
    // POR QUE: Se necesita para representar un estado nuevo en forma de cadena (string)
    private static String convertirTablero (char[][] tablero) {
        String resultado = "";
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                resultado += tablero[i][j];  
            }
        }
        return resultado;
    }

    // QUE: 
    // POR QUE: 
    public static char[][] crearTablero (String cadena, int tamano) {
        char [][] tablero = new char [tamano][tamano];

        // Empieza desde la fila 0 a 5 y cuando llega a 6%6 aumenta la columna, convierte la cadena en tablero
        for (int i = 0; i < cadena.length(); i++)
            tablero[i/tamano][i%tamano] = cadena.charAt(i);

        return tablero;
    }

    // QUE: 
    // POR QUE: 
    public static boolean EstadoObjetivo(String cadena) { // Funcion Objetivo del juego que sirve para detectar si el coche rojo 'A' esta en la salida (2,5)
        int tamano = 6;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == 'A') {
                int fila = i / tamano;
                int columna = i % tamano;
                if (fila == 2 && columna == 5) return true;
            }
        }
        return false;
    }
}