package aula10;

public class Aula10 {
    // escreva os ultimos cinco números desse renge
    static void main() {
        int valorMax = 100;
        for (int i=0; i < valorMax; i++){
            if (i < valorMax - 5){
                continue;
            }else{
                System.out.println(i);
            }
        }
    }
}
