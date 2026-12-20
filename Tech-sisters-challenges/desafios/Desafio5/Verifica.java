package Desafio5;

import java.util.Scanner;

public class Verifica {

    public static int validaSafe(Scanner scanner, String mensagem) {
        int num = 0;
        boolean valida = false;
        while (!valida || num <= 0) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            try {
                num = Integer.parseInt(entrada);
                valida = true;
            } catch (NumberFormatException e) {
                System.out.println("Ops!Digite somente números.");
            }
        }
        return num;
    }
public static int numeroint(Scanner scanner, String mensagem){
    int num = 0;
    boolean valida = false;
    while (num <= 0) {

        System.out.print(mensagem);
        String entrada = scanner.nextLine();
        try {
            num = Integer.parseInt(entrada);
            valida = true;
        } catch (NumberFormatException e) {
            System.out.println("Ops!Digite somente números validos e maiores que zero.");
        }










}
    return num;
}}



