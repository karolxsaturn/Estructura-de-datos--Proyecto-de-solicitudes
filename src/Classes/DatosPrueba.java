/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Classes;

import java.util.Random;

/**
 *
 * @author Karol
 */
public class DatosPrueba {

    //atributos para generar aleatorios
    private Random rnd = new Random();
    private String[] nombres = {"Ana López", "Luis Pérez", "María Soto", "Carlos Ruiz", "Elena Vega", "Jorge Díaz"};
    private String[] departamentos = {"Sistemas", "Contabilidad", "Recursos Humanos", "Dirección", "Almacén"};
    private String[] tipos = {"Hardware", "Software", "Red", "Otro"};
    private String[] prioridades = {"Alta", "Media", "Baja"};
    private String[] problemas = {"No enciende el equipo", "Sin acceso a internet", "Error al abrir el programa", "La impresora no responde", "La pantalla parpadea", "El correo no sincroniza"};
    private String[] equiposRed = {"Switch", "Firewall", "Laptop", "Access Point", "Servidor BD", "PC-Compras", "Scanner"};
    private String[] soluciones = {"Se reinició el equipo", "Se reinstaló el software","Se cambió el cable de red", "Se reemplazó la pieza dañada", "Se actualizó el controlador"};
    private String[] operaciones = {"Registro", "Inicio de atencion", "Resolucion"};

    //elige un elemento cualquiera del arreglo
    private String elegir(String[] opciones) {
        return opciones[rnd.nextInt(opciones.length)];
    }

    //mete a la cola las primeras solicitudes registradas
    public void encolar(Datos datos, int cantidad) {
        for (int i = 0; i < cantidad && i < datos.getCont(); i++) {
            datos.getCola().insertar(datos.getSoli(i));
        }
    }

    //crea una solicitud al azar con un folio que todavía no existe no la registra
    public Solicitud generar(Datos datos) {
        int folio;
        do {
            folio = 1 + rnd.nextInt(99);
        } while (datos.folioExis(folio));

        String fecha = (1 + rnd.nextInt(28)) + "/" + (1 + rnd.nextInt(12)) + "/2026";
        return new Solicitud(folio, elegir(nombres), elegir(departamentos), elegir(problemas),
                elegir(tipos), elegir(prioridades), fecha);
    }

    //registra varias solicitudes al azar
    public void cargar(Datos datos, int cantidad) {
        for (int i = 0; i < cantidad && !datos.lleno(); i++) {
            datos.agregar(generar(datos));
        }
    }

    //Una solicitud puede insertarse si está pendiente y todavia no esta en la cola
    private boolean esCandidata(Datos datos, Solicitud s) {
        return s.getEstado().equals("Pendiente") && !datos.getCola().contiene(s.getFolio());
    }

    //devuelve una solicitud candidata elegida al azar o null si no hay ninguna
    public Solicitud pendienteAlAzar(Datos datos) {
        int disponibles = 0;
        for (int i = 0; i < datos.getCont(); i++) {
            if (esCandidata(datos, datos.getSoli(i))) {
                disponibles++;
            }
        }
        if (disponibles == 0) {
            return null;
        }

        int elegida = rnd.nextInt(disponibles);
        for (int i = 0; i < datos.getCont(); i++) {
            Solicitud s = datos.getSoli(i);
            if (esCandidata(datos, s)) {
                if (elegida == 0) {
                    return s;
                }
                elegida--;
            }
        }
        return null;
    }

    //devuelve una solucion de prueba al azar
    public String solucionAlAzar() {
        return elegir(soluciones);
    }

    //devuelve una operacion de prueba al azar para la pila del historial
    public String operacionAlAzar() {
        return elegir(operaciones);
    }
    //regresa un folio aleatorio en forma de texto
    public String folioAlAzar() {
        return "" + (1 + rnd.nextInt(99));
    }

    //busca un equipo de red que aun no exista en el grafo si ya están todos devuelve null
    public String equipoAlAzar(Grafo g) {
        int ini = rnd.nextInt(equiposRed.length);
        for (int k = 0; k < equiposRed.length; k++) {
            String candidato = equiposRed[(ini + k) % equiposRed.length];
            if (g.buscarVertice(candidato) == -1) {
                return candidato;
            }
        }
        return null;
    }

}
