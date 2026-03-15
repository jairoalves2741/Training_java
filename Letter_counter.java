
/***Contador de letras**
- Faça um programa que:
  1. Peça ao usuário uma palavra ou frase
  2. Mostre quantos caracteres ela tem (incluindo espaços)
 */
import java.util.Scanner;

public class Letter_counter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("------------ Latter Counter ------------- ");
        System.out.println("Type a phrase or word: ");
        String response = sc.nextLine();

        long amount = response.length();

        System.out.println("Your phrase or word has " + amount + " characters");
        sc.close();
    }

}
