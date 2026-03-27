public interface Transformable {
    void rotar(double angulo);
    void trasladar(double dx, double dy);
    void escalar(double factor);
    Punto getCentro();
}
