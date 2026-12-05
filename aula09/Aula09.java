package aula09;

public class Aula09 {
    static void main() {
        int cont = 12;

        while(cont < 10){
            System.out.println(++cont);

        }

        do{
            System.out.println("dentro do do-while");
        }while (cont < 10);

        for(int i=0;i<10;i++){
            System.out.println(i);
        }
    }
}
