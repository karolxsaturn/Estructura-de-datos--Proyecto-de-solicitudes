/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author erick
 */
public class Datos {

    //constante
    public static final int tot = 15;

    //atributos
    private Solicitud[] soli;
    private int cont;
    //pila del historial del operaciones
    private Stack<String> historial;
    //cola de pendientes
    private colaPrioridad fila;
    //lista de pendientes
    private LinkedList resueltas;
    //grafo de conexiones de la institución
    private Grafo grafo;
    //arbol para las estadisticas
    private Tree<Integer> indice;

    //constructor
    public Datos() {
        soli = new Solicitud[tot];
        cont = 0;
        historial = new Stack<>(3 * tot);//se multiplica por tres porque se pueden generar 3 operaciones
        fila = new colaPrioridad();
        resueltas = new LinkedList();
        grafo = new Grafo();
        indice = new Tree<>();

    }

    //getters y setters
    //devuelve todo el arreglo
    public Solicitud[] getSoli() {
        return soli;
    }

    public Solicitud getSoli(int n) {
        return soli[n];
    }

    public void setSoli(Solicitud[] soli) {
        this.soli = soli;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }

    public Stack<String> getHistorial() {
        return historial;
    }

    public void setHistorial(Stack<String> historial) {
        this.historial = historial;
    }

    public colaPrioridad getCola() {
        return fila;
    }

    public void setCola(colaPrioridad fila) {
        this.fila = fila;
    }

    public colaPrioridad getFila() {
        return fila;
    }

    public void setFila(colaPrioridad fila) {
        this.fila = fila;
    }

    public LinkedList getResueltas() {
        return resueltas;
    }

    public void setResueltas(LinkedList resueltas) {
        this.resueltas = resueltas;
    }
    
    public Grafo getGrafo() {
        return grafo;
    }

    public void setGrafo(Grafo grafo) {
        this.grafo = grafo;
    }

    public Tree<Integer> getIndice() {
        return indice;
    }

    public void setIndice(Tree<Integer> indice) {
        this.indice = indice;
    }

    //verifica si el arreglo ya no tiene espacio
    public boolean lleno() {
        return cont == tot;
    }

    //valida si ya hay una solicitud con ese folio recorre las posiciones ocupadas
    public boolean folioExis(int folio) {
        for (int i = 0; i < cont; i++) {
            if (soli[i].getFolio() == folio) {
                return true;
            }
        }
        return false;
    }

    //se encarga de guardar la solicitud en la posicion libre y registra la operacion en el historial
    public boolean agregar(Solicitud s) {
        if (lleno() || folioExis(s.getFolio())) {
            return false;
        }
        soli[cont] = s;
        cont++;
        indice.add(s.getFolio());
        historial.push("Registro de folio: " + s.getFolio());
        return true;
    }
    //devuelve la solicitud con ese folio o null si no existe
    public Solicitud buscar(int folio) {
        for (int i = 0; i < cont; i++) {
            if (soli[i].getFolio() == folio) {
                return soli[i];
            }
        }
        return null;
    }

    //saca de la cola la solicitud que sigue la pasa a "En atención" y registra la operacion en el historial devuelve null si la cola está vacia
    public Solicitud atender() {
        Solicitud s = fila.atender();
        if (s != null) {
            s.setEstado("Por atender");
            historial.push("Inicio atención folio " + s.getFolio());
        }
        return s;
    }

    //marca una solicitud en atencion y anota el movimiento en la pila
    public void iniciarAtencion(Solicitud s) {
        s.setEstado("En atención");
        historial.push("Inicio atención folio " + s.getFolio());
    }

    //cierra la solicitud como resuelta, guarda como se arreglo y la manda resuelta y lo registra en el historial
    public void resolver(Solicitud s, String solucion) {
        s.setEstado("Resuelta");
        s.setSolucion(solucion);
        resueltas.rightInsert(s);
        historial.push("Resolución folio " + s.getFolio());
    }

    //recorre el arbol de forma recursiva y cuenta las solicitudes con ese estado
    public int contarEstado(NodeBT nodo, String estado) {
        if (nodo == null) {
            return 0;
        }
        int propio = 0;
        if (buscar((int) nodo.getData()).getEstado().equals(estado)) {
            propio = 1;
        }
        return propio + contarEstado(nodo.getLeft(), estado) + contarEstado(nodo.getRight(), estado);
    }

    //hace lo mismo que el metodo anterior pero por tipo de problema
    public int contarTipo(NodeBT nodo, String tipo) {
        if (nodo == null) {
            return 0;
        }
        int propio = 0;
        if (buscar((int) nodo.getData()).getTipoProblema().equals(tipo)) {
            propio = 1;
        }
        return propio + contarTipo(nodo.getLeft(), tipo) + contarTipo(nodo.getRight(), tipo);
    }

}
