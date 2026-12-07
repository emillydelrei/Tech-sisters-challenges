package Desafio3;

import Desafio2.validacao;

import java.util.Scanner;

public class MetaPassos {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);



int meta=8000;


        int passosDados= verifica.somenteNum(scanner,"Informe quantos passos você deu hoje : ");

        if(passosDados>meta){
            int resultado= passosDados-meta;
            System.out.printf(" Parabéns! Você ultrapassou a meta por "+ resultado+" passos!");
        } else if (passosDados<meta) {
            int resultado=meta -passosDados;
            System.out.println("Você não bateu a meta. Faltaram "+ resultado+" passos!");
        }else {
            System.out.println("Parabéns! Você bateu a meta exata de 8000 passos.");
        };
 scanner.close();
    }
}
