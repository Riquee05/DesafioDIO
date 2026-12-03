import java.util.Scanner;

public class ControleSimplesDeSaques {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            if (!scanner.hasNextDouble()) return;
            double limiteDiario = scanner.nextDouble();
            if (!Double.isFinite(limiteDiario) || limiteDiario < 0) {
                System.out.println("Limite invalido.");
                return;
            }
            while (scanner.hasNextDouble()) {
                double valorSaque = scanner.nextDouble();
                if (valorSaque == 0) break;
                if (!Double.isFinite(valorSaque) || valorSaque < 0) {
                    System.out.println("Valor de saque invalido.");
                } else if (valorSaque > limiteDiario) {
                    System.out.println("Limite diario de saque excedido.");
                } else {
                    limiteDiario -= valorSaque;
                    System.out.printf(java.util.Locale.ROOT, "Saque realizado. Limite restante: %.2f%n", limiteDiario);
                }
            }
        }
    }
}
