/*  3) **Verificador de par/ímpar**
- Escreva um programa que:
  1. Leia um número inteiro
  2. Diga se ele é **par** ou **ímpar** */

import java.util.Scanner;

public class Odd_or_even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("---------- Odd or Even -----------");
        System.out.println("Enter one number: ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("This number is even");

        } else {
            System.out.println("This number is odd");
        }
        sc.close();
    }
}