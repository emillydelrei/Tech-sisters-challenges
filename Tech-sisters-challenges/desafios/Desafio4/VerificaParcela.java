package Desafio4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class VerificaParcela {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BigDecimal total = lerValor(scanner).add(lerValor(scanner));

        while (desejaAdicionar(scanner)) {
            total = total.add(lerValor(scanner));
        }

        System.out.printf("Total: R$ %.2f%n", total);
        podeParcelar(total);

        scanner.close();
    }

    private static BigDecimal lerValor(Scanner scanner) {
        System.out.print("Insira o valor do produto: ");
        return scanner.nextBigDecimal();
    }

    private static boolean desejaAdicionar(Scanner scanner) {
        System.out.print("Deseja adicionar outro produto? (s/n): ");
        return scanner.next().equalsIgnoreCase("s");
    }

    private static void podeParcelar(BigDecimal total) {
        BigDecimal limite = new BigDecimal("250");

        if (total.compareTo(limite) <= 0) {
            BigDecimal parcela = total.divide(new BigDecimal("5"), 2, RoundingMode.HALF_UP);
            System.out.printf("Pode parcelar em até 5x sem juros! Parcela: R$ %.2f%n", parcela);
        } else {
            System.out.printf("O total excede o limite de R$ 250,00 para parcelar em 5x.%n");
        }
    }

}