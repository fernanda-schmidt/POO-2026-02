import java.util.Scanner;

public class Cantina {

    public static void mostrarMenu() {
        System.out.println("\n=== CANTINA DA ESCOLA ===");
        System.out.println("1 - Registrar venda");
        System.out.println("2 - Consultar total");
        System.out.println("0 - Encerrar");
    }

    public static double registrarVenda(Scanner scanner) {
        System.out.print("Digite o valor da venda: R$ ");
        double venda = scanner.nextDouble();

        System.out.println("Venda registrada!");

        return venda;
    }

    public static void consultarTotal(double total) {
        System.out.printf("Total de vendas: R$ %.2f%n", total);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double total = 0;
        int opcao;

        do {
            mostrarMenu();

            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    total += registrarVenda(scanner);
                    break;

                case 2:
                    consultarTotal(total);
                    break;

                case 0:
                    System.out.println("Cantina encerrada.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}