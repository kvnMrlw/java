package aula11;

public class Aula11 {
    static void main(String[] args) {
        String [] names = new String[2];
        names [0] = "kevin";
        names [1] = "cavalo";

        for (int i = 0; i < names.length ; i++){
            System.out.println(names[i]);
        }

        int [] numbers = {1,2,3};
        for (int i=0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }

        int [] nums = {1,2,3,4,5,6,7,8,9};
        System.out.println(" ");
        for (int num:nums){
            System.out.println(num);
        }

    }
}
