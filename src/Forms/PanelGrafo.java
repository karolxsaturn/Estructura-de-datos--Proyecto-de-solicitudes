/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Forms;

import Classes.Grafo;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author erick
 */
public class PanelGrafo extends JPanel {

    //tamaño de cada vertice
    private static final int RADIO = 24;   
    private Grafo grafo;

    public PanelGrafo() {
        setBackground(new Color(30, 30, 30));
    }

    public void setGrafo(Grafo grafo) {
        this.grafo = grafo;
        repaint();
    }

    //los vertices se acomodan en circulo, aqui sacamos la X del vertice i
    private int posX(int i, int n) {
        double angulo = 2 * Math.PI * i / n - Math.PI / 2;
        int radioCirculo = getWidth() / 2 - 70;
        return (int) (getWidth() / 2 + radioCirculo * Math.cos(angulo));
    }

    //y aqui la Y
    private int posY(int i, int n) {
        double angulo = 2 * Math.PI * i / n - Math.PI / 2;
        int radioCirculo = getHeight() / 2 - 55;
        return (int) (getHeight() / 2 + radioCirculo * Math.sin(angulo));
    }

    //se ejecuta cada vez que se llama repaint(), redibuja todo
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (grafo == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        //para que las lineas y circulos no se vean pixelados
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        FontMetrics fm = g2.getFontMetrics();
        int n = grafo.getN();

        if (n == 0) {
            g2.setColor(Color.GRAY);
            g2.drawString("Agregue vértices para dibujar el grafo", 20, 30);
            return;
        }

        g2.setColor(Color.GRAY);
        g2.drawString("Naranja = inicio, verde = visitado (el número es el orden)", 10, 15);

        //primero las aristas para que queden detras de los circulos
        //j empieza en i + 1 para no dibujar la misma linea dos veces
        g2.setColor(Color.LIGHT_GRAY);
        g2.setStroke(new BasicStroke(2));
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (grafo.existeArista(i, j)) {
                    g2.drawLine(posX(i, n), posY(i, n), posX(j, n), posY(j, n));
                }
            }
        }

        //ahora los vertices
        for (int i = 0; i < n; i++) {
            int x = posX(i, n);
            int y = posY(i, n);
            int orden = grafo.ordenDeVisita(i);

            if (orden == 0) {
                g2.setColor(new Color(70, 130, 180));  
            } else if (orden == 1) {
                g2.setColor(new Color(255, 140, 0));    
            } else {
                g2.setColor(new Color(60, 179, 113));   
            }
            g2.fillOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            g2.setColor(Color.WHITE);
            g2.drawOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);

            //numero de orden de visita adentro del circulo
            if (orden > 0) {
                String num = orden + "";
                g2.drawString(num, x - fm.stringWidth(num) / 2, y + fm.getAscent() / 2 - 2);
            }

            //nombre abajo del circulo
            String nombre = grafo.getNombre(i);
            g2.drawString(nombre, x - fm.stringWidth(nombre) / 2, y + RADIO + 14);
        }
    }
}
