/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vit.devops.macse639.paint;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Paint extends JFrame {

    int x, y;
    Color currentColor = Color.BLACK;

    public Paint() {
        setTitle("Simple Paint");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DrawingPanel panel = new DrawingPanel();

        JButton colorBtn = new JButton("Color");
        JButton clearBtn = new JButton("Clear");

        colorBtn.addActionListener(e -> {
            currentColor = JColorChooser.showDialog(null, "Choose Color", currentColor);
        });

        clearBtn.addActionListener(e -> {
            panel.clear();
        });

        JPanel top = new JPanel();
        top.add(colorBtn);
        top.add(clearBtn);

        add(top, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    class DrawingPanel extends JPanel {
        Image image;
        Graphics g;

        public DrawingPanel() {
            setBackground(Color.WHITE);

            addMouseListener(new MouseAdapter() {
                public void mousePressed(MouseEvent e) {
                    x = e.getX();
                    y = e.getY();
                }
            });

            addMouseMotionListener(new MouseMotionAdapter() {
                public void mouseDragged(MouseEvent e) {
                    if (g == null) return;

                    g.setColor(currentColor);
                    g.drawLine(x, y, e.getX(), e.getY());

                    x = e.getX();
                    y = e.getY();

                    repaint();
                }
            });
        }

        protected void paintComponent(Graphics g1) {
            super.paintComponent(g1);
            if (image == null) {
                image = createImage(getWidth(), getHeight());
                g = image.getGraphics();
                g.setColor(Color.WHITE);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
            g1.drawImage(image, 0, 0, null);
        }

        public void clear() {
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, getWidth(), getHeight());
            repaint();
        }
    }

    public static void main(String[] args) {
        new Paint();
    }
}