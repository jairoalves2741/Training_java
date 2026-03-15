
/*6) **Menor e maior entre 3 números**
- Escreva um programa que:
  1. Leia 3 números (podem ser inteiros)
  2. Imprima qual é o menor e qual é o maior */
import java.util.Scanner;

public class Bigger_and_Smaller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three integer numbers:");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        int bigger = n1;
        int smaller = n1;

        if (n2 < smaller) {
            smaller = n2;
        }
        if (n2 > bigger) {
            bigger = n2;
        }
        if (n3 < smaller) {
            smaller = n3;
        }
        if (n3 > bigger) {
            bigger = n3;
        }

        System.out.println("Chosen numbers: " + n1 + ", " + n2 + ", " + n3);
        System.out.println("the number bigger: " + bigger);
        System.out.println("the number smaller: " + smaller);

        sc.close();
    }
}