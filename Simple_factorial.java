/*5) **Fatorial simples**
- Crie um programa que:
  1. Leia um inteiro `n` (por exemplo, `5`)
  2. Calcule `n!` (fatorial) usando um laço (`for` ou `while`)
  3. Exiba o resultado */

import java.util.Scanner;

public class Simple_factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----------- Calculate Factorial (n!) -------------");
        System.out.println("Enter one integer number:");
        double n = sc.nextInt();
        long factorial = 1;

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }
            System.out.println("The factorial (" + n + "!) is " + factorial);
        }

        sc.close();
    }
}