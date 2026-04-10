package vit.devops.macse639paintapp;

import java.awt.Rectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaintTest {

    // Test 1: Circle object creation
    @Test
    void testCircleCreation() {
        Circle c = new Circle(10, 10, 5);
        assertNotNull(c);
    }

    // Test 2: Rectangle object creation (FIXED)
    @Test
    void testRectangleCreation() {
        Rectangle r = new Rectangle(10, 10); 
        assertNotNull(r);
    }

    // Test 3: Line object creation
    @Test
    void testLineCreation() {
        Line l = new Line(0, 0, 10, 10);
        assertNotNull(l);
    }

    // Test 4: Shape inheritance check
    @Test
    void testShapeInheritance() {
        Circle c = new Circle(5, 5, 2);
        assertTrue(c instanceof Shape);
    }

    // Test 5: CanvasPanel object creation
    @Test
    void testCanvasPanel() {
        CanvasPanel cp = new CanvasPanel();
        assertNotNull(cp);
    }
}