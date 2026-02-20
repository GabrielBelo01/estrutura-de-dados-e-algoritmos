package _4_numberOfStepsToReduceANumberToZero;

public class Main {
    public static void main(String[] args) {

        System.out.println(reduz(14));
    }

    public static int reduz(int num){
        int steps = 0;

        while (num > 0){

            if((num & 1) == 0){
                num >>= 1;
            }
            else{
                num--;
            }

            steps++;
        }

        return steps;
    }

}
