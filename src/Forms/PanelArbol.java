/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Forms;

import Classes.NodeBT;
import Classes.Tree;
import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

/**
 *
 * @author Karol
 */

// esta clase dibuja en un panel el arbol binario
public class PanelArbol extends JPanel {
    //atirubutos
    private Tree<Integer> arbol;
    // folio que se pinta de amarillo
    private int resaltado = -1;   
    private int radio = 14;

    //setter del arbol
    public void setArbol(Tree<Integer> arbol) {
        this.arbol = arbol;
    }

    //setter del resaltado
    public void setResaltado(int folio) {
        this.resaltado = folio;
    }

    //este es el metodo que se encarga de dibujar el arbol
    @Override
    protected void paintComponent(Graphics g) {
        //coloca el color base y un color para las lineas
        super.paintComponent(g);
        g.setColor(Color.BLACK);

        //verifica si el arbol esta vacio o nulo para solo dibujar que el arbol esta vacio
        if (arbol == null || arbol.isEmpty()) {
            g.drawString("Árbol vacío", 10, 25);
            return;
        }

        //la separación vertical se ajusta a la altura del arbol para que quepa en el panel
        int niveles = altura(arbol.getRoot());
        int paso = 50;
        if (niveles > 1) {
            paso = (getHeight() - 60) / (niveles - 1);
            if (paso > 50) {
                paso = 50;
            }
        }
        dibujar(g, arbol.getRoot(), getWidth() / 2, 35, getWidth() / 4, paso);
    }

    /*dibuja el nodo en x o y de forma recursiva, sus hijos izquierdo abajo a la izquierda,
     derecho abajo a la derecha. En cada nivel la separación horizontal se reduce a la mitad*/
    private void dibujar(Graphics g, NodeBT nodo, int x, int y, int sep, int paso) {
        int folio = (int) nodo.getData();

        //primero las lineas para que queden atras de los circulos
        g.setColor(Color.BLACK);
        if (nodo.getLeft() != null) {
            g.drawLine(x, y, x - sep, y + paso);
        }
        if (nodo.getRight() != null) {
            g.drawLine(x, y, x + sep, y + paso);
        }

        //circulo amarillo si es el buscado o el recien insertado, azul claro si es raiz
        if (folio == resaltado) {
            g.setColor(Color.YELLOW);
        } else if (nodo == arbol.getRoot()) {
            g.setColor(Color.CYAN);
        } else {
            g.setColor(Color.WHITE);
        }
        g.fillOval(x - radio, y - radio, 2 * radio, 2 * radio);
        g.setColor(Color.BLACK);
        g.drawOval(x - radio, y - radio, 2 * radio, 2 * radio);

        //folio centrado dentro del circulo
        String texto = folio + "";
        int ancho = g.getFontMetrics().stringWidth(texto);
        g.drawString(texto, x - ancho / 2, y + 4);

        if (nodo == arbol.getRoot()) {
            g.drawString("Raíz", x - 14, y - radio - 4);
        }

        //nodos hijos
        if (nodo.getLeft() != null) {
            dibujar(g, nodo.getLeft(), x - sep, y + paso, sep / 2, paso);
        }
        if (nodo.getRight() != null) {
            dibujar(g, nodo.getRight(), x + sep, y + paso, sep / 2, paso);
        }
    }

    //cuantos niveles tiene el arbol calculado de forma recursiva
    private int altura(NodeBT nodo) {
        if (nodo == null) {
            return 0;
        }
        int izq = altura(nodo.getLeft());
        int der = altura(nodo.getRight());
        if (izq > der) {
            return izq + 1;
        }
        return der + 1;
    }
}
