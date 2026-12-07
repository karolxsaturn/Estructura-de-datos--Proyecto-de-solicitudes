/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author erick
 */
public class Grafo {

    //constante
    public static final int MAX = 10;

    //atributos
    private String[] nombres;   // nombre de cada vértice
    private int[][] ady;        // matriz de adyacencia: 1 = hay conexión, 0 = no hay
    private int n;              // cantidad de vértices ocupados

    // orden en que se visitaron los vértices en el último recorrido (DFS o BFS)
    private int[] recorrido;
    private int numRec;

    //constructor
    public Grafo() {
        nombres = new String[MAX];
        ady = new int[MAX][MAX];
        n = 0;
        recorrido = new int[MAX];
        numRec = 0;
    }

    //getters
    public int getN() {
        return n;
    }

    public String getNombre(int i) {
        return nombres[i];
    }

    public int getNumRec() {
        return numRec;
    }

    public boolean lleno() {
        return n == MAX;
    }

    public boolean existeArista(int i, int j) {
        return ady[i][j] == 1;
    }

    //devuelve la posición del vértice con ese nombre o -1 si no existe
    public int buscarVertice(String nombre) {
        for (int i = 0; i < n; i++) {
            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    //agrega un vértice; devuelve false si está lleno o si el nombre ya existe
    public boolean agregarVertice(String nombre) {
        if (lleno() || buscarVertice(nombre) != -1) {
            return false;
        }
        nombres[n] = nombre;
        n++;
        return true;
    }

    //conecta dos vértices (no dirigido, se marca en los dos sentidos)
    public boolean conectar(int i, int j) {
        if (i < 0 || j < 0 || i >= n || j >= n || i == j || existeArista(i, j)) {
            return false;
        }
        ady[i][j] = 1;
        ady[j][i] = 1;
        return true;
    }

    //recorrido en profundidad (recursivo)
    public void dfs(int inicio) {
        boolean[] visitado = new boolean[MAX];
        numRec = 0;
        dfsRec(inicio, visitado);
    }

    private void dfsRec(int v, boolean[] visitado) {
        visitado[v] = true;
        recorrido[numRec] = v;
        numRec++;
        for (int j = 0; j < n; j++) {
            if (ady[v][j] == 1 && !visitado[j]) {
                dfsRec(j, visitado);
            }
        }
    }

    //recorrido en amplitud (usa una cola con arreglo)
    public void bfs(int inicio) {
        numRec = bfsEn(inicio, recorrido);
    }

    //hace el BFS y guarda el orden en 'salida'; devuelve cuántos vértices visitó
    private int bfsEn(int inicio, int[] salida) {
        boolean[] visitado = new boolean[MAX];
        int[] cola = new int[MAX];   // cada vértice entra una sola vez, con MAX alcanza
        int frente = 0;
        int fin = 0;
        int cont = 0;

        visitado[inicio] = true;
        cola[fin] = inicio;
        fin++;

        while (frente < fin) {
            int v = cola[frente];
            frente++;
            salida[cont] = v;
            cont++;
            for (int j = 0; j < n; j++) {
                if (ady[v][j] == 1 && !visitado[j]) {
                    visitado[j] = true;
                    cola[fin] = j;
                    fin++;
                }
            }
        }
        return cont;
    }

    //dice si se puede llegar de origen a destino pasando por otros vértices
    //(no cambia el último recorrido que se está mostrando)
    public boolean hayCamino(int origen, int destino) {
        int[] temp = new int[MAX];
        int cuantos = bfsEn(origen, temp);
        for (int k = 0; k < cuantos; k++) {
            if (temp[k] == destino) {
                return true;
            }
        }
        return false;
    }

    //devuelve en qué lugar se visitó el vértice i (1, 2, 3...) o 0 si no se visitó
    public int ordenDeVisita(int i) {
        for (int k = 0; k < numRec; k++) {
            if (recorrido[k] == i) {
                return k + 1;
            }
        }
        return 0;
    }

    //borra el último recorrido
    public void limpiarRecorrido() {
        numRec = 0;
    }

    //el último recorrido como texto: A -> B -> C
    public String getRecorridoTexto() {
        String texto = "";
        for (int k = 0; k < numRec; k++) {
            texto += nombres[recorrido[k]];
            if (k < numRec - 1) {
                texto += " -> ";
            }
        }
        return texto;
    }

    //carga una red de ejemplo para demostrar el grafo
    public void cargarPrueba() {
        String[] equipos = {"Router", "Servidor", "Sistemas", "Contabilidad", "Almacén", "PC-Sistemas", "Impresora"};
        for (int i = 0; i < equipos.length; i++) {
            agregarVertice(equipos[i]);
        }
        conectar(0, 1); // Router - Servidor
        conectar(0, 3); // Router - Contabilidad
        conectar(1, 2); // Servidor - Sistemas
        conectar(1, 4); // Servidor - Almacén
        conectar(2, 5); // Sistemas - PC-Sistemas
        conectar(3, 4); // Contabilidad - Almacén
        // Impresora queda sin conexiones para probar "no hay conexión"
    }
}
