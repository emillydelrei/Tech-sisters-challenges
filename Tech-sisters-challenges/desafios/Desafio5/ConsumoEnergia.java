package Desafio5;

import java.util.Scanner;

public class ConsumoEnergia {
    public static void ConsumoEnergia(String[] args) {

        Scanner scaner = new Scanner(System.in);

        int quantidadeDias = 0;
        int informeKLW = 0;

        System.out.println("Quantidade de dias: ");
        quantidadeDias = scaner.nextInt();

        System.out.println("Quantidade de informa de klw utilizada nesses dias :");
        informeKLW = scaner.nextInt();

        System.out.println(" o Consumo total foi de: "+ informeKLW);
    }
}
