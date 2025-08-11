import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de litros vendidos: ");
        double litros = sc.nextDouble();
        sc.nextLine();

        System.out.print("Digite o tipo de combustível (A - álcool, G - gasolina): ");
        String tipo = sc.nextLine().trim().toUpperCase();

        double precoLitro = 0;
        double desconto = 0;

        if (tipo.equals("A")) {
            precoLitro = 1.90;
            if (litros <= 20) {
                desconto = 0.03;
            } else {
                desconto = 0.05;
            }
        } else if (tipo.equals("G")) {
            precoLitro = 2.50;
            if (litros <= 20) {
                desconto = 0.04;
            } else {
                desconto = 0.06;
            }
        } else {
            System.out.println("Tipo de combustível inválido.");
            return;
        }
        double precoTotal = litros * precoLitro;
        double valorDesconto = precoTotal * desconto;
        double valorAPagar = precoTotal - valorDesconto;

        System.out.printf("Valor total sem desconto: R$ %.2f%n", precoTotal);
        System.out.printf("Desconto aplicado: R$ %.2f%n", valorDesconto);
        System.out.printf("Valor a pagar: R$ %.2f%n", valorAPagar);
    }
}
