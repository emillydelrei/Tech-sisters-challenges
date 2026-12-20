package Desafio5;

import java.util.Scanner;

public class ConsumoEnergia {
    public static void main(String[] args) {
   int neutro=1;
        Scanner scaner = new Scanner(System.in);

        int informeKLW = 0;

        int quantidadeDias = Verifica.validaSafe(scaner,"Informe a quantidade de dias ");

        while (neutro<=quantidadeDias) {
          int total= Verifica.numeroint(scaner, "digite a quantidade de KLV que foi ultilizada por dia : ");
            informeKLW += total;
           neutro++;
        }
        System.out.println(" o Consumo total foi de " + informeKLW+" KLV em "+quantidadeDias+" dias,");
        System.out.println(" Sendo consumido em media " + informeKLW/quantidadeDias+" KLV por dia");

    }
}
