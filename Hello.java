
/*  1) **“Olá, Mundo!” + entrada do usuário**
- Escreva um programa que:
  1. Exiba `Olá, Mundo!`
  2. Peça ao usuário para digitar seu nome
  3. Em seguida, imprima `Olá, <nome>!`
 */
import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Hello World!");
        System.out.println("Type your name: ");
        String name = sc.nextLine();

        System.out.println("Hello " + name + " how are you?");
        sc.close();
    }

}
