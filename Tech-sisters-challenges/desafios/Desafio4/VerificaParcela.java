package Desafio4;
import java.util.Scanner;

public class VerificaParcela {
    public static void main(String[] args) {

     Scanner scanner = new Scanner(System.in);


        System.out.println("Insira o valor do primeiro produto: ");
        int produtoA = scanner.nextInt();
        System.out.println("Insira o valor do segundo produto: ");
        int produtoB = scanner.nextInt();

        int somaProduto=produtoA+produtoB;
        int somaTotal;
        System.out.printf("Deseja adicionar o valor de outro produto? ");
        String opcao = scanner.next();

        if (opcao.equalsIgnoreCase("sim")){

            while(true){
            System.out.printf("Insira o valor: ");
            int valor = scanner.nextInt();
            somaTotal= valor+somaProduto;
            System.out.printf("Deseja adicionar o valor de outro produto? ");
            String opcaoA = scanner.next();
                if (opcaoA.equalsIgnoreCase("não") ){
                    break;
                }}


        }else {


        }



    }
}
