import java.util.List;
import java.util.ArrayList;

public class SistemaFormas {
    public static void main(String[] args) {
        List<Figura> formas = new ArrayList<>();
        formas.add(new Triangulo(new Punto(0, 0), new Punto(3, 0), new Punto(0, 4)));
        formas.add(new Circulo(5.0));
        formas.add(new Rectangulo(4.0, 6.0));

        for (Figura figura : formas) {
            if (figura instanceof Transformable) {
                Transformable t = (Transformable) figura;
                t.trasladar(10, 5);
                t.rotar(45);
                t.escalar(2);
            }
            figura.dibujar();
            System.out.println("Área: " + figura.calcularArea());
            System.out.println("Perímetro: " + figura.calcularPerimetro());
        }
    }
}
