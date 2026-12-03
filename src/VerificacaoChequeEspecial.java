import java.util.Scanner;

public class VerificacaoChequeEspecial {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double saldo = scanner.nextDouble();
            double saque = scanner.nextDouble();
            double limiteChequeEspecial = 500;

            if (!Double.isFinite(saldo) || !Double.isFinite(saque) || saldo < 0 || saque <= 0) {
                System.out.println("Valor invalido.");
            } else if (saque <= saldo) {
                System.out.println("Transacao realizada com sucesso.");
            } else if (saque - saldo <= limiteChequeEspecial) {
                System.out.println("Transacao realizada com sucesso utilizando o cheque especial.");
            } else {
                System.out.println("Transacao nao realizada. Limite do cheque especial excedido.");
            }
        }
    }
}
