public class Triangulo extends Forma {
    private Punto v1, v2, v3;

    public Triangulo(Punto v1, Punto v2, Punto v3) {
        super(calcularCentro(v1, v2, v3));
        this.v1 = v1;
        this.v2 = v2;
        this.v3 = v3;
    }

    private static Punto calcularCentro(Punto v1, Punto v2, Punto v3) {
        return new Punto((v1.x + v2.x + v3.x) / 3, (v1.y + v2.y + v3.y) / 3);
    }

    @Override
    public double calcularArea() {
        return Math.abs((v1.x * (v2.y - v3.y) +
                         v2.x * (v3.y - v1.y) +
                         v3.x * (v1.y - v2.y)) / 2);
    }

    @Override
    public double calcularPerimetro() {
        return distancia(v1, v2) + distancia(v2, v3) + distancia(v3, v1);
    }

    private double distancia(Punto p1, Punto p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando triángulo con centro en " + centro.x + ", " + centro.y);
    }

    @Override
    public void rotar(double angulo) {
        v1.rotar(angulo);
        v2.rotar(angulo);
        v3.rotar(angulo);
        super.rotar(angulo);
    }

    @Override
    public void trasladar(double dx, double dy) {
        v1.trasladar(dx, dy);
        v2.trasladar(dx, dy);
        v3.trasladar(dx, dy);
        super.trasladar(dx, dy);
    }
}
