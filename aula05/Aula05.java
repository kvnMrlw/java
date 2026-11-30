package aula05;

public class Aula05 {
    static void main(String[] args) {
        // operadores aritiméticos e relacionais
        int number = 15;
        int remainder = number % 2;

        if (remainder == 0) {
            System.out.println("O número é par");
        } else {
            System.out.println("O número é impar");
        }
        relacao(args);
        logico(args);
    }

    public static void relacao(String[] args) {
        // operadores relacionais

        int x = 20;
        int y = 10;

        boolean isDezMaiorQueX = 10 > x;
        boolean isDezMenorQueX = 10 < x;
        boolean isDezIgualX = 10 == x;
        boolean isDezIgualY = 10 == y;
        boolean isDezDiferenteY = 10 != y;


        System.out.println(isDezMaiorQueX);
        System.out.println(isDezMenorQueX);
        System.out.println(isDezIgualX);
        System.out.println(isDezIgualY);
        System.out.println(isDezDiferenteY);

    }


    static void logico(String[] args) {

        // operaderes logicos

        int idade = 17;
        boolean maiorDeIdade;

        if (idade < 18) {
            maiorDeIdade = false;
        } else {
            maiorDeIdade = true;

        }
        boolean cartaDeMotorista = false;

        if (maiorDeIdade == true) {
            cartaDeMotorista = true;
        }

        System.out.printf("é %b que o fulano é maior de idade %n", maiorDeIdade);
        System.out.printf("carteira %b %n", cartaDeMotorista);

        boolean podeDirigir = cartaDeMotorista && maiorDeIdade;

        System.out.printf("É %b que o cidadão tem permissão de dirigir", podeDirigir);


    }
}