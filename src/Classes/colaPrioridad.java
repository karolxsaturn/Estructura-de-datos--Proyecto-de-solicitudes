/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

/**
 *
 * @author Karol
 */
public class colaPrioridad {

    //atributos
    private Queue<Solicitud> alta = new Queue<>(Datos.tot);
    private Queue<Solicitud> media = new Queue<>(Datos.tot);
    private Queue<Solicitud> baja = new Queue<>(Datos.tot);
    
    //metodos
    //devuelve la cola que corresponde al texto de la prioridad
    private Queue<Solicitud> colaDe(String prioridad) {
        if (prioridad.equals("Alta")) return alta;
        if (prioridad.equals("Media")) return media;
        return baja;
    }

    //inserta la solicitud al final de la cola de su prioridad
    public void insertar(Solicitud s) {
        colaDe(s.getPrioridad()).insert(s);
    }

    //indica si no hay ninguna solicitud pendiente en las tres colas
    public boolean isEmpty() {
        return alta.isEmpty() && media.isEmpty() && baja.isEmpty();
    }

    //saca y devuelve la que sigue primero alta, luego media y al final baja devuelve null si todas están vacias
    public Solicitud atender() {
        if (!alta.isEmpty()) return alta.delete();
        if (!media.isEmpty()) return media.delete();
        if (!baja.isEmpty()) return baja.delete();
        return null;
    }

    // Devuelve la que sigue sin sacarla. Devuelve null si todas están vacías.
    public Solicitud siguiente() {
        if (!alta.isEmpty()) return alta.get(0);
        if (!media.isEmpty()) return media.get(0);
        if (!baja.isEmpty()) return baja.get(0);
        return null;
    }

    //total de solicitudes en espera
    public int length() {
        return alta.length() + media.length() + baja.length();
    }

    // Devuelve la solicitud en la posición i del orden de atención
    // (0 = frente). Trata las tres colas como una sola fila: altas, medias y bajas.
    public Solicitud get(int i) {
        if (i < alta.length()) return alta.get(i);
        i -= alta.length();
        if (i < media.length()) return media.get(i);
        i -= media.length();
        return baja.get(i);
    }

    //indica si ya hay una solicitud con ese folio esperando en la cola
    public boolean contiene(int folio) {
        for (int i = 0; i < length(); i++) {
            if (get(i).getFolio() == folio) return true;
        }
        return false;
    }
}
