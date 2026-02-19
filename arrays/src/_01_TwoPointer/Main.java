package _01_TwoPointer;

public class Main {
    public static void main(String[] args) {
        String palavra = "leirbag seuqram oleb";
        char[] letras = palavra.toCharArray();

        int left = 0;

        while (left < letras.length) {


            while (left < letras.length && letras[left] == ' ') left++;

            int right = left;

            while (right < letras.length && letras[right] != ' ') right++;


            int i = left;
            int j = right - 1;

            while (i < j) {
                char temp = letras[i];
                letras[i] = letras[j];
                letras[j] = temp;
                i++;
                j--;
            }


            left = right;
        }

        System.out.println(new String(letras));

    }
}
