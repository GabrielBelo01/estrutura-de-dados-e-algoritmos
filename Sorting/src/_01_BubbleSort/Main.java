package _01_BubbleSort;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        int[] array = {1,2,3,4,5};

        System.out.println(Arrays.toString(array));

        bubble(array);

        System.out.println(Arrays.toString(array));
    }

    public static int[] bubble(int[] array){

        for(int i = 0; i < array.length; i++){
            boolean isSorted = true;
            System.out.println("Dentro do primeiro FOR(I)"+Arrays.toString(array));
            for(int j = 0; j < array.length - 1; j++){
                System.out.println("Dentro do segundo FOR(J)"+Arrays.toString(array));

                if(array[j] > array[j+1]){
                    isSorted = false;
                    int varTemporario = array[j];

                    array[j] = array[j+1];
                    array[j+1] = varTemporario;
                }

            }

            if(isSorted) break;
        }

        return array;
    }

}
