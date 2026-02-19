package _02_BinarySearch;

public class Main {
    public static void main(String[] args) {

        int[] numeros = new int[10000];

        for (int i = 0; i < 10000; i++) {
            numeros[i] = i + 1;
        }


        int lo = 0;
        int hi = numeros.length;
        int n = 123;
        int cc = 0;

        while (lo<hi){
            cc++;
            int mid = (lo+hi) / 2;

            if(numeros[mid] == n){
                System.out.println("Achou: "+n);
                System.out.println(cc);
                return;
            }
            else if (numeros[mid] < n){
                lo = mid+1;
            }
            else{
                hi = mid;
            }


        }


    }
}
