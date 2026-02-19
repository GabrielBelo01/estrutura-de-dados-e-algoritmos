import java.util.LinkedHashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println(primeiroCaractereUnico("leetcode"));
    }

    public static int primeiroCaractereUnico(String texto) {

        Map<Character, int[]> dadosCaracteres = new LinkedHashMap<>();

        for (int indice = 0; indice < texto.length(); indice++) {
            char caractereAtual = texto.charAt(indice);

            if (!dadosCaracteres.containsKey(caractereAtual)) {
                dadosCaracteres.put(caractereAtual, new int[]{indice, 1});
            } else {
                dadosCaracteres.get(caractereAtual)[1] += 1;
            }
        }

        for (Map.Entry<Character, int[]> entrada : dadosCaracteres.entrySet()) {
            if (entrada.getValue()[1] == 1) {
                return entrada.getValue()[0];
            }
        }

        return -1;
    }
}
