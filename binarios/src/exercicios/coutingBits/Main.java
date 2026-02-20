package exercicios.coutingBits;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] bits = countBits(2);

        System.out.println(Arrays.toString(bits));

    }

    public static int[] countBits(int num) {
        int[] f = new int[num + 1];

        for (int i=1; i<=num; i++) {
            f[i] = f[i >> 1] + (i & 1);
        }

        return f;
    }


}
