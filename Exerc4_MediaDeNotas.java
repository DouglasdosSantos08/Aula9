package Aula9_FOR_EACH;

import java.util.Scanner;

public class Exerc4_MediaDeNotas {

    public static void main(String[] args) {

        int nota = 0;
double soma = 0, media = 0;
        
     

        Scanner sc = new Scanner(System.in);

        
          System.out.println("Quantas Notas você quer fazer a média?");
        int quantidade = sc.nextInt();

        int[] num = new int[quantidade];
        System.out.println("");
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Digite a sua " + (i + 1) + "° Nota");
            num[i] = sc.nextInt();

     
        }
        
        for (double numero : num) {
            soma = soma + numero; 
            media = soma / quantidade;
            
        }
   System.out.println("Sua média e de "+ media);
            

        
    }

}
