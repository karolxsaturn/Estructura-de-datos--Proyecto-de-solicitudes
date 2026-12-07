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

    private Random rnd = new Random();

    private String[] nombres = {"Ana López", "Luis Pérez", "María Soto", "Carlos Ruiz", "Elena Vega", "Jorge Díaz"};
    private String[] departamentos = {"Sistemas", "Contabilidad", "Recursos Humanos", "Dirección", "Almacén"};
    private String[] tipos = {"Hardware", "Software", "Red", "Otro"};
    private String[] prioridades = {"Alta", "Media", "Baja"};
    private String[] problemas = {"No enciende el equipo", "Sin acceso a internet", "Error al abrir el programa",
        "La impresora no responde", "La pantalla parpadea", "El correo no sincroniza"};
    private String[] equiposRed = {"Switch", "Firewall", "Laptop", "Access Point", "Servidor BD", "PC-Compras", "Scanner"};

    // Elige un elemento cualquiera del arreglo.
    private String elegir(String[] opciones) {
        return opciones[rnd.nextInt(opciones.length)];
    }

    // Mete a la cola las primeras solicitudes registradas.
    public void encolar(Datos datos, int cantidad) {
        for (int i = 0; i < cantidad && i < datos.getCont(); i++) {
            datos.getCola().insertar(datos.getSoli(i));
        }
    }

    // Crea una solicitud al azar con un folio que todavía no existe. No la registra.
    public Solicitud generar(Datos datos) {
        int folio;
        do {
            folio = 1 + rnd.nextInt(99);
        } while (datos.folioExis(folio));

        String fecha = (1 + rnd.nextInt(28)) + "/" + (1 + rnd.nextInt(12)) + "/2026";
        return new Solicitud(folio, elegir(nombres), elegir(departamentos), elegir(problemas),
                elegir(tipos), elegir(prioridades), fecha);
    }

    //Registra varias solicitudes al azar.
    public void cargar(Datos datos, int cantidad) {
        for (int i = 0; i < cantidad && !datos.lleno(); i++) {
            datos.agregar(generar(datos));
        }
    }

    // Una solicitud puede insertarse si está pendiente y todavía no está en la cola.
    private boolean esCandidata(Datos datos, Solicitud s) {
        return s.getEstado().equals("Pendiente") && !datos.getCola().contiene(s.getFolio());
    }

// Devuelve una solicitud candidata elegida al azar, o null si no hay ninguna.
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

        int elegida = rnd.nextInt(disponibles);   // posición entre las candidatas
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

    private String[] soluciones = {"Se reinició el equipo", "Se reinstaló el software",
        "Se cambió el cable de red", "Se reemplazó la pieza dañada", "Se actualizó el controlador"};

    public String solucionAlAzar() {
        return elegir(soluciones);
    }
    
    private String[] operaciones = {"Registro", "Inicio de atencion", "Resolucion"};

    public String operacionAlAzar() {
        return elegir(operaciones);
    }

    public String folioAlAzar() {
        return ""+(1+rnd.nextInt(99));
    }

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
