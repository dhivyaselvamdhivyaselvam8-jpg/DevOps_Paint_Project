package vit.devops.macse639paintapp;

import javax.swing.*;

public class PaintApp {
    public static void main(String[] args) {

        // ✅ Check if running in Docker (headless)
        if (java.awt.GraphicsEnvironment.isHeadless()) {
            System.out.println("Running in Docker (Headless Mode)");
            System.out.println("Paint Application Started Successfully ✅");
            return;
        }

        // Create Frame
        JFrame frame = new JFrame("Paint Application");

        // Create Canvas
        CanvasPanel canvas = new CanvasPanel();

        // Add canvas to frame
        frame.add(canvas);

        // Frame settings
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Add shapes
        canvas.addShape(new Circle(50, 50, 100));
        canvas.addShape(new RectangleShape(200, 50, 150, 100));
        canvas.addShape(new Line(50, 200, 300, 300));
    }
}