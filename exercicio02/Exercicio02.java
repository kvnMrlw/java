package exercicio02;

public class Exercicio02 {
    static void main() {
        // deve-se calcular em quantas vezes pode se pagar um carro
        // condição parcela deve ser maior ou igual a 1000

        double valorDoCarro = 50000;
        int i = 1;

        while (true){
            if( valorDoCarro / i > 1000){
                i += 1;
            } else if ( valorDoCarro / i <= 1000 ) {
                System.out.println(i);
                break;
            }

        }

    }
}
