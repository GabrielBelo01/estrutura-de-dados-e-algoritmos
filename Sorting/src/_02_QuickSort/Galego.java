package _02_QuickSort;
    public class Galego {

    public static void main(String[] args) {
        int[] arrayTeste = {10, 7, 8, 9, 1, 5};

        System.out.print("Array desordenado: ");
        for (int n : arrayTeste) System.out.print(n + " ");
        
        quicksort(arrayTeste, 0, arrayTeste.length - 1);

        System.out.print("\nArray ordenado: ");
        for (int n : arrayTeste) System.out.print(n + " ");

    }



    public static void quicksort(int[] array, int indiceInicio, int indiceFim) {

        if (indiceInicio < indiceFim) {

            int indicePivo = particionar(array, indiceInicio, indiceFim);

            quicksort(array, indiceInicio, indicePivo - 1);
            quicksort(array, indicePivo + 1, indiceFim);
        }

    }

    private static int particionar(int[] array, int indiceInicio, int indiceFim) {
        int valorPivo = array[indiceFim];
        int ultimaPosicaoMenores = indiceInicio - 1;

        for (int indiceAtual = indiceInicio; indiceAtual < indiceFim; indiceAtual++) {
            if (array[indiceAtual] <= valorPivo) {
                ultimaPosicaoMenores++;

                int valorTemporario = array[ultimaPosicaoMenores];
                array[ultimaPosicaoMenores] = array[indiceAtual];
                array[indiceAtual] = valorTemporario;
            }
        }

        int valorTemporario = array[ultimaPosicaoMenores + 1];
        array[ultimaPosicaoMenores + 1] = array[indiceFim];
        array[indiceFim] = valorTemporario;

        return ultimaPosicaoMenores + 1;
    }


}

