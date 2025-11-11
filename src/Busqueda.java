import java.util.*;

public class Busqueda {
    private Set<String> visitados;
    private LinkedList<Nodo> frontera;
    private ArrayList<String> camino;

    private long ET;  // tiempo ejecucion
    private int TN;   // total nodos generados
    private int CN;   // nodos podados
    private int EN;   // nodos expandidos
    private int DF;   // profundidad maxima

    public Busqueda() {
        visitados = new HashSet<>();
        frontera = new LinkedList<>();
        camino = new ArrayList<>();
    }

    // Inserta un nodo ordenado en la frontera segun compareTo
    public void insertarNodoFrontera(Nodo nodo) {
        int i = 0;
        while (i < frontera.size() && frontera.get(i).compareTo(nodo) <= 0) {
            i++;
        }
        frontera.add(i, nodo);
    }

    // Extrae el primer nodo de la frontera
    public Nodo extraerNodoFrontera() {
        if (frontera.isEmpty()) return null;
        return frontera.removeFirst();
    }

    public List<String> buscar(String estadoInicial, String estrategia, int profMax) {
        long t0 = System.nanoTime();
        TN = CN = EN = DF = 0;

        Nodo inicial = new Nodo(estadoInicial, "___", null, 0, estrategia);
        insertarNodoFrontera(inicial);
        TN++;

        camino.add(inicial.id+",none,"+inicial.accion+","+inicial.estado+","+inicial.costo+","+inicial.profundidad+","+inicial.heuristica+","+inicial.valor);

        while (!frontera.isEmpty()) {
            Nodo nodoActual = extraerNodoFrontera();
            EN++;

            if (nodoActual.profundidad > DF) {
                DF = nodoActual.profundidad;
            }

            if (Rushhour.EstadoObjetivo(nodoActual.estado)) { // comparamos si ya encontramos la solucion
                System.out.println("Estado objetivo encontrado");
                long t1 = System.nanoTime();
                ET = (t1 - t0) / 1000;
                return camino;
            }

            if (visitados.contains(nodoActual.estado) && nodoActual.profundidad < profMax) { // podamos el nodo que ya ha sido visitado
                CN++;
                continue;
            }
            visitados.add(nodoActual.estado);

            List<String> sucesores = Rushhour.sucesores(nodoActual.estado); // llamo los sucesores del nodo estado
            for (String s : sucesores) {
                System.out.println("Sucesor generado:"+s);
                String[] partes = s.split(",");
                String accion = partes[0];
                String nuevoEstado = partes[1];
                int costo = Integer.parseInt(partes[2]);

                if (!visitados.contains(nuevoEstado) && nodoActual.profundidad < profMax) {
                    Nodo nuevoNodo = new Nodo(nuevoEstado, accion, nodoActual, costo, estrategia);
                    insertarNodoFrontera(nuevoNodo);
                    TN++;

                    camino.add(nuevoNodo.id+","+nodoActual.id+","+nuevoNodo.accion+","+nuevoNodo.estado+","+nuevoNodo.costo+","+nuevoNodo.profundidad+","+nuevoNodo.heuristica+","+nuevoNodo.valor);
                } else {
                    CN++;
                }
            }
        }

        long t1 = System.nanoTime();
        ET = (t1 - t0) / 1000;
        return null;
    }
    
    public void mostrarEstadisticas() {
        System.out.println("ET: " + ET); // El tiempo de ejecucion (µs)
        System.out.println("TN: " + TN); // total nodos generados
        System.out.println("CN: " + CN); // Los nodos podados
        System.out.println("EN: " + EN); // Los nodos expandidos
        System.out.println("DF: " + DF); // La profundidad maxima
    }


// java -jar rushhour.jar solver -s oooGoooFoGBBEFAAHJEoCCHJEDDDIJooooIo --strategy DFS --depth 20

// [0,none,___,oooGoooFoGBBEFAAHJEoCCHJEDDDIJooooIo,0,0,0,0]
// [1,0,C-1,oooGoooFoGBBEFAAHJECCoHJEDDDIJooooIo,5,1,0,-1]
// [9,1,E+1,oooGooEFoGBBEFAAHJECCoHJoDDDIJooooIo,10,2,0,-2]
// [14,9,C+1,oooGooEFoGBBEFAAHJEoCCHJoDDDIJooooIo,15,3,0,-3]
// [22,14,D-1,oooGooEFoGBBEFAAHJEoCCHJDDDoIJooooIo,20,4,0,-4]
// [29,22,C-1,oooGooEFoGBBEFAAHJECCoHJDDDoIJooooIo,25,5,0,-5]
// [37,29,E+1,EooGooEFoGBBEFAAHJoCCoHJDDDoIJooooIo,30,6,0,-6]
// [40,37,C+1,EooGooEFoGBBEFAAHJooCCHJDDDoIJooooIo,35,7,0,-7]
// [47,40,C-2,EooGooEFoGBBEFAAHJCCooHJDDDoIJooooIo,39,8,0,-8]
// [55,47,D+1,EooGooEFoGBBEFAAHJCCooHJoDDDIJooooIo,44,9,0,-9]
// [58,55,C+1,EooGooEFoGBBEFAAHJoCCoHJoDDDIJooooIo,49,10,0,-10]
// [63,58,C+1,EooGooEFoGBBEFAAHJooCCHJoDDDIJooooIo,54,11,0,-11]
// [77,63,F+1,EFoGooEFoGBBEoAAHJooCCHJoDDDIJooooIo,59,12,0,-12]
// [4826,77,A-1,EFoGooEFoGBBEAAoHJooCCHJoDDDIJooooIo,64,13,0,-13]
// [4837,4826,C-1,EFoGooEFoGBBEAAoHJoCCoHJoDDDIJooooIo,69,14,0,-14]
// [4848,4837,D-1,EFoGooEFoGBBEAAoHJoCCoHJDDDoIJooooIo,74,15,0,-15]
// [5576,4848,G-3,EFooooEFooBBEAAoHJoCCGHJDDDGIJooooIo,77,16,0,-16]
// [6837,5576,B-2,EFooooEFBBooEAAoHJoCCGHJDDDGIJooooIo,81,17,0,-17]
// [7049,6837,H+2,EFooHoEFBBHoEAAooJoCCGoJDDDGIJooooIo,85,18,0,-18]
// [7119,7049,J-1,EFooHoEFBBHoEAAooooCCGoJDDDGIJooooIJ,90,19,0,-19]
// [7180,7119,A+3,EFooHoEFBBHoEoooAAoCCGoJDDDGIJooooIJ,93,20,0,-20]

// Mostrando las estadísticas
// java -jar rushhour.jar solver -s oooGoooFoGBBEFAAHJEoCCHJEDDDIJooooIo --strategy DFS --depth 20 --stats

// [0,none,___,oooGoooFoGBBEFAAHJEoCCHJEDDDIJooooIo,0,0,0,0]
// [1,0,C-1,oooGoooFoGBBEFAAHJECCoHJEDDDIJooooIo,5,1,0,-1]
// [9,1,E+1,oooGooEFoGBBEFAAHJECCoHJoDDDIJooooIo,10,2,0,-2]
// [14,9,C+1,oooGooEFoGBBEFAAHJEoCCHJoDDDIJooooIo,15,3,0,-3]
// [22,14,D-1,oooGooEFoGBBEFAAHJEoCCHJDDDoIJooooIo,20,4,0,-4]
// [29,22,C-1,oooGooEFoGBBEFAAHJECCoHJDDDoIJooooIo,25,5,0,-5]
// [37,29,E+1,EooGooEFoGBBEFAAHJoCCoHJDDDoIJooooIo,30,6,0,-6]
// [40,37,C+1,EooGooEFoGBBEFAAHJooCCHJDDDoIJooooIo,35,7,0,-7]
// [47,40,C-2,EooGooEFoGBBEFAAHJCCooHJDDDoIJooooIo,39,8,0,-8]
// [55,47,D+1,EooGooEFoGBBEFAAHJCCooHJoDDDIJooooIo,44,9,0,-9]
// [58,55,C+1,EooGooEFoGBBEFAAHJoCCoHJoDDDIJooooIo,49,10,0,-10]
// [63,58,C+1,EooGooEFoGBBEFAAHJooCCHJoDDDIJooooIo,54,11,0,-11]
// [77,63,F+1,EFoGooEFoGBBEoAAHJooCCHJoDDDIJooooIo,59,12,0,-12]
// [4826,77,A-1,EFoGooEFoGBBEAAoHJooCCHJoDDDIJooooIo,64,13,0,-13]
// [4837,4826,C-1,EFoGooEFoGBBEAAoHJoCCoHJoDDDIJooooIo,69,14,0,-14]
// [4848,4837,D-1,EFoGooEFoGBBEAAoHJoCCoHJDDDoIJooooIo,74,15,0,-15]
// [5576,4848,G-3,EFooooEFooBBEAAoHJoCCGHJDDDGIJooooIo,77,16,0,-16]
// [6837,5576,B-2,EFooooEFBBooEAAoHJoCCGHJDDDGIJooooIo,81,17,0,-17]
// [7049,6837,H+2,EFooHoEFBBHoEAAooJoCCGoJDDDGIJooooIo,85,18,0,-18]
// [7119,7049,J-1,EFooHoEFBBHoEAAooooCCGoJDDDGIJooooIJ,90,19,0,-19]
// [7180,7119,A+3,EFooHoEFBBHoEoooAAoCCGoJDDDGIJooooIJ,93,20,0,-20]

// ET: 804814
// TN: 7192
// EN: 866
// CN: 6226
// DF: 20
}
