import java.time.LocalDateTime;

public class Reserva {
    private LocalDateTime inicio;
    private LocalDateTime fin;

    public Reserva(LocalDateTime inicio, LocalDateTime fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public boolean seSuperpone(Reserva otra) {
        return inicio.isBefore(otra.fin) && fin.isAfter(otra.inicio);
    }

    @Override
    public String toString() {
        return "Reserva de " + inicio + " a " + fin;
    }
}
