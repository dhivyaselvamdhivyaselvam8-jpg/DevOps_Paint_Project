
package vit.devops.macse639paintapp;

class RectangleShape extends Shape {
    private int width, height;

    public RectangleShape(int x, int y, int w, int h) {
        super(x, y);
        this.width = w;
        this.height = h;
    }

    @Override
    public void draw(java.awt.Graphics g) {
        g.drawRect(x, y, width, height);
    }
}

