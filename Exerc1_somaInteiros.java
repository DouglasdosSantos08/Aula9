
package Aula9_FOR_EACH;

import java.util.ArrayList;
import java.util.Scanner;


public class Exerc1_somaInteiros {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
      
    
 int[] numeros = {5, 10, 15, 20};
        int soma = 0;

        for (int numero : numeros) {
            soma = soma + numero; 
        }

        System.out.println("A soma dos elementos é: " + soma);
    }
}