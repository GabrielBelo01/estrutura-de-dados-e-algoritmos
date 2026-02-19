package _02_QuickSort;

import java.util.ArrayList;
import java.util.List;

public class QuickSortComListas {
    public static void main(String[] args) {
        List<Integer> lista = List.of(0, 3, 6, 7, 8, 4, 2, 1, 5);

        List<Integer> ordenado = quickSort(new ArrayList<>(lista));

        System.out.println(ordenado);
    }


    public static List<Integer> quickSort(List<Integer> lista) {
        if (lista.size() <= 1) {
            return lista;
        } else {
            int pivo = lista.getFirst();

            List<Integer> menoresOuIguaisAoPivo = new ArrayList<>();
            List<Integer> maioresQueOPivo = new ArrayList<>();

            // equivalente ao list comprehension do Python
            for (int i = 1; i < lista.size(); i++) {
                int valor = lista.get(i);

                if (valor <= pivo) {
                    menoresOuIguaisAoPivo.add(valor);
                } else {
                    maioresQueOPivo.add(valor);
                }
            }

            List<Integer> resultado = new ArrayList<>();

            resultado.addAll(quickSort(menoresOuIguaisAoPivo));
            resultado.add(pivo);
            resultado.addAll(quickSort(maioresQueOPivo));

            return resultado;
        }
    }

}

