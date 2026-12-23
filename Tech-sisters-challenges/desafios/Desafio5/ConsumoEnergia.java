package Desafio5;

import java.util.Scanner;

public class ConsumoEnergia {
    public static void main(String[] args) {
   int neutro=1;
        Scanner scaner = new Scanner(System.in);

        int informeKLW = 0;

        int meta= Verifica.validaSafe(scaner, "Qual seria sua meta de consumo diario? ");
        int quantidadeDias = Verifica.validaSafe(scaner,"Informe a quantidade de dias ");

        while (neutro<=quantidadeDias) {
          int total= Verifica.numeroint(scaner, "digite a quantidade de KLV que foi ultilizada por dia : ");
            informeKLW += total;
           neutro++;
        }
        System.out.println(" o Consumo total foi de " + informeKLW+" KLV em "+quantidadeDias+" dias,");
        System.out.println(" Sendo consumido em media " + informeKLW/quantidadeDias+" KLV por dia");

        if (informeKLW/quantidadeDias <= meta){

            System.out.println("Parabens! o consumo medio está dentro do limite ("+meta+").");
        } else if (informeKLW/quantidadeDias>meta) {
            System.out.println("ATENÇÃO! o consumo diario ficou acima do limite.");
        }else {

            System.out.println("Entrada invalida.");
        }
scaner.close();

    }
}
