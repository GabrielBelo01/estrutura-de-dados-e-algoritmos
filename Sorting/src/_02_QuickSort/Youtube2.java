package _02_QuickSort;

import java.util.Arrays;

public class Youtube2 {

    public static void main(String[] args) {

        int[] array = {9,2,1,3,4,7,6,8,1};
        System.out.println(Arrays.toString(array));

        quickSort(array);
        System.out.println(Arrays.toString(array));

    }

    public static void quickSort(int[] vetor) {
        quickSort(vetor, 0, vetor.length - 1);
    }

    public static void quickSort(int[] vetor, int indiceInicio, int indiceFim) {

        int pivo = vetor[indiceInicio]; // pega o VALOR;

        int esq = indiceInicio; // pega o INDICE
        int dir = indiceFim; // pegha o INDICE

        while (esq <= dir){

            while(vetor[esq] < pivo) esq++;
            while (vetor[dir] > pivo) dir--;

            if(esq <= dir){
                trocar(vetor, indiceInicio, indiceFim-1);
                esq++;
                dir--;
            }
        }

        if(esq < indiceFim){
            quickSort(vetor, esq, indiceFim);
        }

        if(dir > indiceInicio){
            quickSort(vetor, indiceInicio, dir);
        }
    }

    public static void trocar (int[] vetor, int i, int j){
        int aux = vetor[i];
        vetor[i] = vetor[j];
        vetor[j] = aux;
    }
}
