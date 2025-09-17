
package Aula9_FOR_EACH;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc2_ListaMaiusculas {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> letras = new ArrayList<>();
        
        String opc;
        
         for (int i = 0; i < 4; i++) {
            System.out.println("Digite a " + (i + 1) + " Letra :");
            opc = teclado.nextLine();
            letras.add(opc);

        }
        System.out.println("Palavras em Maiúsculas ");
         for (String letra : letras) {
             System.out.println(letra.toUpperCase());
        
    }
        
        
        
        
        
        
        
        
        
    }
 
    
}
