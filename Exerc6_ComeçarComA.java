
package Aula9_FOR_EACH;

import java.util.ArrayList;
import java.util.Scanner;


public class Exerc6_ComeçarComA {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        
       nomes.add("Ana");
        nomes.add("Amanda");
        nomes.add("Bruno");
        nomes.add("Alice");
        nomes.add("Carlos");
        nomes.add("André");

        int contador = 0;

        for (String nome : nomes) {
            if (nome.startsWith("A")) {
                contador++;
            }
        }

        System.out.println("Quantidade de nomes que começam com 'A': " + contador);
        
        
        
    }
    
}
