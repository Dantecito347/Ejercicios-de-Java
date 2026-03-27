import java.util.*;
import java.util.stream.Collectors;

public class Main {
      public static void main(String[] args) {
            List<Integer> numeros = new ArrayList<>();
            for (int i = 1; i <= 20; i++) {
                  numeros.add(i);
            }

            List<Integer> resultado = numeros.stream()
                                         .filter(n -> n % 2 == 0)   // pares
                                         .filter(n -> n > 10)       // mayores a 10
                                         .collect(Collectors.toList());

        // Mostrar resultado
        System.out.println("Números pares mayores a 10: " + resultado);
        }

        
    }