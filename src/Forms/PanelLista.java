package Forms;

import Classes.LinkedList;
import Classes.Node;
import Classes.Solicitud;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;


/**
*
*@author Karol
*/

/* esta clase dibuja en un panel la lista enlazada: una caja por nodo con su folio,
 * una flecha hacia el siguiente siguendo el orden de "primero", "ultimo" y "null" al final
 * el nodo "actual" se pinta de amarillo
 */
public class PanelLista extends JPanel {

    private LinkedList<Solicitud> lista;
    private Node actual;

    public void setLista(LinkedList<Solicitud> lista) {
        this.lista = lista;
    }

    public void setActual(Node actual) {
        this.actual = actual;
    }

    //se ejecuta cada vez que se llama repaint(), redibuja todo desde cero
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);

        if (lista == null || lista.isEmpty()) {
            g.drawString("Lista vacía", 10, 55);
            return;
        }
        
        //tamaño de las cajas, separación entre ellas y posición donde se va dibujando
        int ancho = 34, alto = 30, espacio = 14, y = 40;
        int x = 10;
        int medio = y + alto / 2;
        
        //recorremos la lista de principio a fin
        Node n = lista.getHead();
        while (n != null) {
            Solicitud s = (Solicitud) n.getData();

            //caja del nodo, amarilla si es el actual
            g.setColor(n == actual ? Color.YELLOW : Color.WHITE);
            g.fillRect(x, y, ancho, alto);
            g.setColor(Color.BLACK);
            g.drawRect(x, y, ancho, alto);
            g.drawString(s.getFolio() + "", x + 5, y + 19);

            //etiquetas del primer y último nodo
            if (n == lista.getHead()) {
                g.drawString("Primero", x - 2, y - 8);
            }
            if (n == lista.getTail()) {
                g.drawString("Último", x - 2, y + alto + 16);
            }

            //flecha al siguiente nodo, o null si es el último
            if (n.getLink() != null) {
                int fin = x + ancho + espacio;
                g.drawLine(x + ancho, medio, fin, medio);
                //punta de la flecha
                g.drawLine(fin - 4, medio - 3, fin, medio);   
                g.drawLine(fin - 4, medio + 3, fin, medio);
            } else {
                g.drawString("null", x + ancho + 6, medio + 4);
            }
            //avanzamos a la siguiente caja y al siguiente nodo
            x += ancho + espacio;
            n = n.getLink();
        }
    }
}
