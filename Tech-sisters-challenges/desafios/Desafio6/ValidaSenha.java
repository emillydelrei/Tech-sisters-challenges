package Desafio6;

import java.util.Scanner;

public class ValidaSenha {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        boolean valida;

        do {
            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine();
            boolean maiuscula = false, minuscula = false, numero = false, especial = false;

            for (char c : senha.toCharArray()) {
                if (Character.isUpperCase(c)) maiuscula = true;
                else if (Character.isLowerCase(c)) minuscula = true;
                else if (Character.isDigit(c)) numero = true;
                else if (!Character.isWhitespace(c)) especial = true;
            }

            if (senha.length() < 8) System.out.println("Mínimo de 8 caracteres.");
            if (!maiuscula) System.out.println("Falta letra maiúscula.");
            if (!minuscula) System.out.println("Falta letra minúscula.");
            if (!numero) System.out.println("Falta número.");
            if (!especial) System.out.println("Falta caractere especial.");

            valida = senha.length() >= 8 && maiuscula && minuscula && numero && especial;
        } while (!valida);

        System.out.println("Senha válida!");
    scanner.close();
    }

}
