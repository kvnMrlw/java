package aula07;

public class Aula07 {
    static void main(String[] args) {
        // exercio de imposto de acordo com o sálario
        // de 0 até 34712 = 9.70%
        // de 34713 até 68507 = 37.35%
        // de 68508 pra cima = 49.50%

        String name = "kevin";
        double salario = 23000;
        float impost = 0;

        if (salario > 0 && salario <= 34712 ){
            impost = 9.70f;
        } else if (salario > 34713 && salario <= 68507 ) {
            impost = 37.35f;
        } else if (salario >= 68508) {
            impost = 49.50f;
        }

        double quantoPagar = impost * salario / 100;

        System.out.printf("O cliente %s vai pagar %.2f de taxa tendo que desenbolsar assim %.2f ", name, impost, quantoPagar);
    }
}

