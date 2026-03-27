public class Punto {
    double x, y;

    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void rotar(double angulo) {
        double rad = Math.toRadians(angulo);
        double nx = x * Math.cos(rad) - y * Math.sin(rad);
        double ny = x * Math.sin(rad) + y * Math.cos(rad);
        x = nx;
        y = ny;
    }

    public void trasladar(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public void escalar(double factor) {
        x *= factor;
        y *= factor;
    }
}
