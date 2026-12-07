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

    private static final int RADIO = 24;   // radio de cada vértice
    private Grafo grafo;

    public PanelGrafo() {
        setBackground(new Color(30, 30, 30));
    }

    public void setGrafo(Grafo grafo) {
        this.grafo = grafo;
        repaint();
    }

    // posición X del vértice i (los vértices se acomodan en círculo)
    private int posX(int i, int n) {
        double angulo = 2 * Math.PI * i / n - Math.PI / 2;
        int radioCirculo = getWidth() / 2 - 70;
        return (int) (getWidth() / 2 + radioCirculo * Math.cos(angulo));
    }

    // posición Y del vértice i
    private int posY(int i, int n) {
        double angulo = 2 * Math.PI * i / n - Math.PI / 2;
        int radioCirculo = getHeight() / 2 - 55;
        return (int) (getHeight() / 2 + radioCirculo * Math.sin(angulo));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (grafo == null) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        FontMetrics fm = g2.getFontMetrics();
        int n = grafo.getN();

        if (n == 0) {
            g2.setColor(Color.GRAY);
            g2.drawString("Agregue vértices para dibujar el grafo", 20, 30);
            return;
        }

        // leyenda
        g2.setColor(Color.GRAY);
        g2.drawString("Naranja = inicio, verde = visitado (el número es el orden)", 10, 15);

        // aristas (se dibujan primero para que queden detrás de los vértices)
        g2.setColor(Color.LIGHT_GRAY);
        g2.setStroke(new BasicStroke(2));
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (grafo.existeArista(i, j)) {
                    g2.drawLine(posX(i, n), posY(i, n), posX(j, n), posY(j, n));
                }
            }
        }

        // vértices
        for (int i = 0; i < n; i++) {
            int x = posX(i, n);
            int y = posY(i, n);
            int orden = grafo.ordenDeVisita(i);

            if (orden == 0) {
                g2.setColor(new Color(70, 130, 180));   // no visitado
            } else if (orden == 1) {
                g2.setColor(new Color(255, 140, 0));    // vértice de inicio
            } else {
                g2.setColor(new Color(60, 179, 113));   // visitado
            }
            g2.fillOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);
            g2.setColor(Color.WHITE);
            g2.drawOval(x - RADIO, y - RADIO, RADIO * 2, RADIO * 2);

            // número de orden de visita dentro del vértice
            if (orden > 0) {
                String num = orden + "";
                g2.drawString(num, x - fm.stringWidth(num) / 2, y + fm.getAscent() / 2 - 2);
            }

            // nombre debajo del vértice
            String nombre = grafo.getNombre(i);
            g2.drawString(nombre, x - fm.stringWidth(nombre) / 2, y + RADIO + 14);
        }
    }
}
