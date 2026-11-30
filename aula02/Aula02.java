package aula02;
// aula sobre tipos primitivos
import java.util.Scanner;

public class Aula02 {
    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite sua idade: ");

        int idade = scanner.nextInt();

        System.out.print("Digite sua idade: ");

        int idade2 = scanner.nextInt();

        int soma = idade + idade2;

        System.out.print(soma);

        scanner.close();
    }
}
