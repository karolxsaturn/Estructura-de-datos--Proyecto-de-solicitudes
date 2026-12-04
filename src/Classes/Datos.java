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

    public static final int MAX = 15;
    public static Solicitud[] soli = new Solicitud[MAX];
    public static int cont = 0;

    public static boolean lleno() {
        return cont == MAX;
    }
    
    public static boolean folioExis(int folio) {
        for (int i = 0; i < cont; i++) {
            if (soli[i].getFolio() == folio) {
                return true;
            }
        }
        return false;
    }

    public static boolean agregar(Solicitud s) {
        if (lleno() || folioExis(s.getFolio())) {
            return false;
        }
        soli[cont] = s;
        cont++;
        return true;
    }
}
