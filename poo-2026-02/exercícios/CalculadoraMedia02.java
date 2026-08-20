import java.util.Scanner;
import java.util.Locale;

public class CalculadoraMedia02 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            scanner.useLocale(Locale.US);

            System.out.print("Digite a nota 01: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Digite a nota 02: ");
            double nota2 = scanner.nextDouble();

            double media = (nota1 + nota2) / 2;

            if (media < 0 || media > 10) {
                System.out.println("Nota inválida");
            } else if (media >= 7) {
                System.out.println("Média Final: " + media +"\nAprovado");
            } else if (media >= 5) {
                System.out.println("Média Final: " + media +"\nRecuperação");
            } else {
                System.out.println("Média Final: " + media +"\nReprovado");
            }
        }
    }
}