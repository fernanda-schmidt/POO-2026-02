import java.util.Scanner;
import java.util.Locale;

public class CalculadoraMedia {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);

            double nota1 = scanner.nextDouble();
            double nota2 = scanner.nextDouble();
            double media = (nota1 + nota2) / 2;

            System.out.printf("Media: %.1f%n", media);
        }
    }
}
