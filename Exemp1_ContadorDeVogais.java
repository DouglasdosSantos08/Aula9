
package Aula9_FOR_EACH;

import java.util.Scanner;

public class Exemp1_ContadorDeVogais {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
 
        System.out.println("Digite uma Frase: ");
        String frase = teclado.nextLine(); //converte para minusculo
        
        int contadorvogais = 0;
        
        for (char letra : frase.toCharArray()) {
           if (letra == 'a' || letra == 'c' || letra == 'i' || letra == 'o' || letra == 'u') { 
               contadorvogais++;
               
               
              }
   
        }
        System.out.println("A frase contém " + contadorvogais + "vogais");    

            
            }
         
    
}
