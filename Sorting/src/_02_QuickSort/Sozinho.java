package _02_QuickSort;

import java.util.Arrays;

public class Sozinho {

    public static void main(String[] args) {

        int[] vetor =  {3,5,1,6,8,12,1,9};
        System.out.println(Arrays.toString(vetor));

        quickSort(vetor);
        System.out.println(Arrays.toString(vetor));


    }

    public static void quickSort(int[] vetor){
        quickSort(vetor, 0, vetor.length -1);
    }

    public static void quickSort(int[]vetor, int indiceInicio, int indiceFinal){
        int pivo = vetor[indiceInicio];
        int esq = indiceInicio;
        int dir = indiceFinal;


        while (esq <= dir){

            while (vetor[esq] < pivo) esq++;
            while(vetor[dir] > pivo) dir--;

            if(esq <= dir){
                int aux = vetor[esq];

                vetor[esq] = vetor[dir];
                vetor[dir] = aux;

                esq++;
                dir--;
            }
        }

        if (indiceInicio < dir)
            quickSort(vetor, indiceInicio, dir);

        if (esq < indiceFinal)
            quickSort(vetor, esq, indiceFinal);
    }


}
