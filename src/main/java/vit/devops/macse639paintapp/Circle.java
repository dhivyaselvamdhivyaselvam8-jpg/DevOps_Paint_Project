
package vit.devops.macse639paintapp;
class Circle extends Shape {
    private int radius;

    public Circle(int x, int y, int radius) {
        super(x, y);
        this.radius = radius;
    }

    @Override
    public void draw(java.awt.Graphics g) {
        g.drawOval(x, y, radius, radius);
        System.out.println("");
    }
}
