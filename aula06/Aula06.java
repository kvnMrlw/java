package aula06;

public class Aula06 {
    static void main(String[] args) {
        // estrutura condicional operador ternário
        // ex: (condição) ? oque_retorna_true : oque_retorna_false

        double salario = 4000;

        String bom = "bom";
        String ruim = "ruim";

        String resultado = salario < 2000 ? ruim : bom;

        System.out.printf(resultado);


    }
}
