import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Rushhour{
    public static int tamano = 6; // Atributo necesario para todos los metodos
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
                List<String> nuevosEstados = sucesores(cadena);  
                for (int i = 0; i < nuevosEstados.size(); i++)
                    System.out.println("["+nuevosEstados.get(i)+"]");
                break;

            case "solver":
                String estrategia = null;
                int profMax = 999999999;
                boolean mostrarStats = false;
            
                for (int i = 3; i < args.length; i++) {
                    switch (args[i]) {
                        case "--strategy":
                            if (i + 1 < args.length) {
                                estrategia = args[i + 1];
                                i++;
                            } else {
                                System.out.println("Falta el nombre de la estrategia tras --strategy");
                                return;
                            }
                            break;

                        case "--depth":
                            if (i + 1 < args.length) {
                                profMax = Integer.parseInt(args[i + 1]);
                                i++;
                            } else {
                                System.out.println("Falta el valor de profundidad tras --depth");
                                return;
                            }
                            break;

                        case "--stats":
                            mostrarStats = true;
                            break;
                    }
                }
                if (args.length < 4) {
                    System.out.println("Tienes que utilizar una de estas estrategias: BFS, DFS o UCS");
                    return;
                }
                if (!"BFS".equals(estrategia) && !"DFS".equals(estrategia) && !"UCS".equals(estrategia)) {
                    System.out.println("Estrategia invalida, utiliza una de estas estrategias: BFS, DFS o UCS");
                    break;
                }

                Busqueda buscador = new Busqueda();
                List<String> resultado = buscador.buscar(cadena, estrategia, profMax);
                if (resultado != null){
                    for (String r : resultado)
                        System.out.println(r);
                    if (mostrarStats) buscador.mostrarEstadisticas();
                }
                else
                    System.out.println("No se ha encontrado solucion");
                
                break;

            default:
                System.out.println("Debes de poner en el comando la accion verify, question, sucessors o solver");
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

    // QUE: Actualiza el movimiento realizado por un vehiculo
    // POR QUE: Se necesita para mover los vehiculos por el tablero
    public static String AplicaMovimiento (String cadena, String movimiento, List<Coche> listaPoscionesCoche){
        char [][] tablero = crearTablero(cadena);
        
        String[] desglosar = movimiento.split("\\+|\\-");
        char letra = desglosar[0].charAt(0);
        int pasos = Integer.parseInt(desglosar[1]);

        //inicializamos variables
        int fila, columna, longitud, nuevaColumna, nuevaFila;
        boolean vertical;
        Coche coche;

        for(int i=0; i<listaPoscionesCoche.size(); i++){
            if(listaPoscionesCoche.get(i).getLetra() == letra){
                coche = listaPoscionesCoche.get(i);
                fila = coche.getPosicionFila(0);
                columna = coche.getPosicionColumna(0);
                longitud = coche.getLongitud();
                vertical = listaPoscionesCoche.get(i).getVertical();
                
                nuevaColumna = columna;
                nuevaFila = fila;

                if(movimiento.contains("+") && !vertical){ // movimiento a la derecha
                    for (int p = 1; p <= pasos; p++) {
                        if (columna + p -1 >= tamano || tablero[fila][columna + longitud + p -1] != 'o') return "Movimiento con celda ocupada o fuera de los limites del tablero en: "+letra+"+"+pasos;
                        tablero[fila][columna + p -1] = 'o'; 
                        tablero[fila][columna + longitud + p -1] = letra;
                    }
                    nuevaColumna = columna + pasos;
                }else if (movimiento.contains("+") && vertical){ // movimiento abajo
                    for (int p = 1; p <= pasos; p++) {
                        if (fila + longitud + p -1 >= tamano || tablero[fila + longitud + p -1][columna] != 'o') return "Movimiento con celda ocupada o fuera de los limites del tablero en: "+letra+"+"+pasos;
                        tablero[fila + p - 1][columna] = 'o';
                        tablero[fila + longitud + p -1][columna] = letra;
                    }
                    nuevaFila = fila + pasos;
                }else if (movimiento.contains("-") && !vertical){ // movimiento a la izquierda
                    for (int p = 1; p <= pasos; p++) {
                        if (columna-p <0 ||  tablero[fila][columna-p] != 'o') return "Movimiento con celda ocupada o fuera de los limites del tablero en: "+letra+"-"+pasos;
                        tablero[fila][columna+longitud-p] = 'o'; 
                        tablero[fila][columna-p] = letra; 
                    }
                    nuevaColumna = columna - pasos;
                } else { // movimiento arriba
                    for (int p = 1; p <= pasos; p++) {
                        if (fila + p - longitud +1 < 0 || tablero[fila + p - longitud +1][columna] != 'o') return "Movimiento con celda ocupada o fuera de los limites del tablero en: "+letra+"-"+pasos;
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
        List<Coche> listaPosicionesCoche = new ArrayList<>();
        boolean [][] visitado = new boolean[tamano][tamano];

        char [][] tablero = crearTablero(cadena); // creamos un tablero
    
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

                    while ((j+1 < tamano) && tablero[i][j+1] == letra){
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
                    // Vehiculo de longitud 1
                    coche = new Coche(letra, 1, false); // orientacion arbitraria para un coche de tamaño 1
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

        char [][] tablero = crearTablero(cadena); // creacion del tablero
        
        // inicalizamos variables
        Coche coche;
        int fila, columna, longitud, pasos;
        char letra;
        boolean tableroCreado;
        String movimiento, nuevaCadena;
        char [][] tableroTemporal=null;

        for(int i=0; i<listaPosicionesCoche.size(); i++){
            // Posicion inicial del coche, junto con sus datos
            coche = listaPosicionesCoche.get(i);
            fila = coche.getPosicionFila(0);
            columna = coche.getPosicionColumna(0);
            longitud = coche.getLongitud();
            letra = coche.getLetra();
            
            pasos = 1;
            tableroCreado = false;

            // Coche en horizontal
            if (!coche.getVertical()){ 
                // mover a la derecha el coche          
                while (columna + longitud + pasos - 1 < tamano && tablero[fila][columna + longitud + pasos -1] == 'o') {
                    if (!tableroCreado) {
                        tableroTemporal = crearTablero(cadena);
                        tableroCreado = true;
                    }

                    tableroTemporal[fila][columna + pasos -1] = 'o'; // vacia la celda de la izquierda
                    tableroTemporal[fila][columna + longitud + pasos -1] = letra; // agrega la posicion nueva del coche

                    movimiento = letra+"+"+pasos;
                    nuevaCadena = convertirTablero(tableroTemporal);
                    nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultmio dato

                    pasos++;
                }
                
                // Mover a la izquierda el coche
                pasos = 1;
                tableroCreado = false;
                while (columna - pasos >= 0 && tablero[fila][columna - pasos] == 'o') {
                    if (!tableroCreado) {
                        tableroTemporal = crearTablero(cadena);
                        tableroCreado = true;
                    }

                    tableroTemporal[fila][columna+longitud-pasos] = 'o'; // vacia la celda de la derecha
                    tableroTemporal[fila][columna-pasos] = letra; // agrega la posicion nueva del coche

                    movimiento = letra+"-"+pasos;
                    nuevaCadena = convertirTablero(tableroTemporal);
                    nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultimo dato

                    pasos++;
                }
    
            } else { // Coche en vertical  

                // mover hacia arriba
                while (fila - pasos >= 0 && tablero[fila - pasos][columna] == 'o') {
                    if (!tableroCreado) {
                        tableroTemporal = crearTablero(cadena);
                        tableroCreado = true;
                    }

                    tableroTemporal[fila + longitud - pasos][columna] = 'o';
                    tableroTemporal[fila - pasos][columna] = letra; // ocupa la posicion nueva del coche

                    movimiento = letra+"+"+pasos;
                    nuevaCadena = convertirTablero(tableroTemporal);
                    nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultimo dato

                    pasos++;
                }   
                
                pasos = 1;
                tableroCreado = false;
                // mover el coche hacia abajo        
                while (fila + longitud + pasos - 1 < tamano && tablero[fila + longitud + pasos - 1][columna] == 'o') {
                    if (!tableroCreado) {
                        tableroTemporal = crearTablero(cadena);
                        tableroCreado = true;
                    }

                    tableroTemporal[fila + pasos - 1][columna] = 'o';
                    tableroTemporal[fila + longitud + pasos -1][columna] = letra; // ocupa la posicion nueva del coche

                    movimiento = letra+"-"+pasos;
                    nuevaCadena = convertirTablero(tableroTemporal);
                    nuevosEstados.add(movimiento+','+nuevaCadena+','+ (tamano-pasos)); // el coste el ultmio dato

                    pasos++;
                }
            }
        }
        return nuevosEstados;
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

    // QUE: Crea una matriz cuadrada con los datos de la cadena
    // POR QUE: Se necesita para representar la cadena
    public static char[][] crearTablero (String cadena) {
        char [][] tablero = new char [tamano][tamano];

        // Empieza desde la fila 0 a 5 y cuando llega a 6%6 aumenta la columna, convierte la cadena en tablero
        for (int i = 0; i < cadena.length(); i++)
            tablero[i/tamano][i%tamano] = cadena.charAt(i);

        return tablero;
    }

    // QUE: Detecta si el estado esta en la funcion objetivo
    // POR QUE: Se necesita para saber si el vehiculo rojo ha llegado a la salida
    public static boolean EstadoObjetivo(String cadena) { 
        // Funcion Objetivo del juego que sirve para detectar si el coche rojo 'A' esta en la salida (2,5)
        int fila, columna;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == 'A') {
                fila = i / tamano;
                columna = i % tamano;
                if (fila == 2 && columna == 5) return true;
            }
        }
        return false;
    }

}