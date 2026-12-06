package aula10;

public class Aula10 {
    // escreva os ultimos cinco números desse renge
    static void main() {
        int valorMin = 1;
        int valorMax = 10;
        for (int i=0; valorMin < valorMax; i++){
            if (i <= valorMax - 5){
                continue;
            }else{
                System.out.println(i);
            }
        }
    }
}
