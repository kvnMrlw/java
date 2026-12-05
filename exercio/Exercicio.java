package exercio;

public class Exercicio {
    static void main() {
        // O desafio é escrever todos os números pares de 1 até 1.000.000
        for(int i=0; i < 1000000; ++i){
            if ( i % 2 == 0) {
                System.out.println(i);
            }
        }

    }
}
