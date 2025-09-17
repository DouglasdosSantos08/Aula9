
package Aula9_FOR_EACH;

import java.util.Scanner;

public class Exerc5_MaioresQue10 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
 
        
        int cont = 0;
        
   
          System.out.println("Quantas Numeros você quer digitar?");
        int quantidade = sc.nextInt();

        int[] num = new int[quantidade];
        System.out.println("");
        for (int i = 0; i < quantidade; i++) {
            System.out.println("Digite o " + (i + 1) + " Número ");
            num[i] = sc.nextInt();

     
        }
        
        for (int numero : num) {
            if (numero > 10) {
                cont++;
                
                
            }
          
 
            }
        
          System.out.println(cont + " Números Maiores que 10");
        
    }
    
}
