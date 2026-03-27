public abstract class Forma implements Figura, Transformable {
    protected Punto centro;

    public Forma(Punto centro) {
        this.centro = centro;
    }

    @Override
    public Punto getCentro() {
        return centro;
    }

    @Override
    public void rotar(double angulo) {
        centro.rotar(angulo);
    }

    @Override
    public void trasladar(double dx, double dy) {
        centro.trasladar(dx, dy);
    }

    @Override
    public void escalar(double factor) {
        centro.escalar(factor);
    }
}
