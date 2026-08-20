import java.util.Scanner;
import java.util.Locale;

public class CalculadoraMedia02 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);

            double nota1 = scanner.nextDouble();
            double nota2 = scanner.nextDouble();
            double media = (nota1 + nota2) / 2;

            if (media < 0 || media > 10) {
                System.out.println("Nota inválida");
            } else if (media >= 7) {
                System.out.println("Aprovado");
            } else if (media >= 5) {
                System.out.println("Recuperação");
            } else {
                System.out.println("Reprovado");
            }
        }
    }
}