package Aula9_FOR_EACH;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc3_MaiorNum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.println("Digite Quantos Números você quer Comparar:");
        int quantidade = sc.nextInt();

        int[] num = new int[quantidade];
        System.out.println("Digite os Números");
        for (int i = 0; i < quantidade; i++) {
            System.out.println("numero" + (i + 1));
            num[i] = sc.nextInt();

        }
        int maior = num[0];
        for (int numero : num) {

            

          if (numero > maior) {
            maior = numero;  
          }  
          
        }
        System.out.println("o maior número é " + maior);  

    }

}
