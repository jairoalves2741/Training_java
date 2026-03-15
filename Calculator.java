/*  2) **Calculadora simples**
- Crie um programa que:
  1. Peça 2 números inteiros ao usuário
  2. Imprima a soma, subtração, multiplicação e divisão desses números (divisão inteira)
 */

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Type first number: ");
        double numberOne = sc.nextDouble();

        System.out.println("Type second number: ");
        double numberTwo = sc.nextDouble();
        sc.nextLine();

        System.out.println("Operation(+, -, *, / ) :");
        String operation = sc.nextLine();

        double sum = numberOne + numberTwo;
        double subtractiom = numberOne - numberTwo;
        double multiplication = numberOne * numberTwo;
        double division = numberOne / numberTwo;

        switch (operation) {
            case "+" -> System.out.println(numberOne + " + " + numberTwo + " = " + sum);
            case "-" -> System.out.println(numberOne + " - " + numberTwo + " = " + subtractiom);
            case "*" -> System.out.println(numberOne + " * " + numberTwo + " = " + multiplication);
            case "/" -> {
                if (numberTwo != 0) {
                    System.out.println(numberOne + " / " + numberTwo + " = " + (numberOne / numberTwo));
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
            }
            default -> System.out.println("Invalid operation selected.");

        }
        sc.close();
    }
}