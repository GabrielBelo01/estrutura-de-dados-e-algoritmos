package exercicios.numberOf1Bits;

public class Main {
    public static void main(String[] args) {

        System.out.println(contadorBits(5));

    }

    public static int contadorBits(int num){
        int countBit = 0;

        while (num > 0){
            if((num & 1) == 1){
                countBit++;
            }
            num = num>>1;
        }

        return countBit;
    }
}
