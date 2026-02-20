package _02_operadores;

public class Main {
    public static void main(String[] args) {

        System.out.println("AND");
        int x = 5 & 5; // 101 and 101 = 101
        int y = 4 & 5; // 100 and 101 = 100
        int w = 12 & 8; // 1100 and 1000 = 1000
        int j = 0b11010 & 0b110011; //  0b011010 and 0b110011 = 0b010010
        int a = 111 & 1;
        System.out.println(a);
        System.out.println(j);
        System.out.println(w);
        System.out.println(x);
        System.out.println(y);

        System.out.println("==============");
        System.out.println();
        System.out.println("==============");

        System.out.println("OR");
        int b = 13 | 5; //1101 or 101 = 1101
        int c = 1 | 2 | 4; // 001 or 010 or 100 = 111

        System.out.println(c);
        System.out.println(b);

        System.out.println("==============");
        System.out.println();
        System.out.println("==============");

        System.out.println("XOR");
        int d = 5 ^ 5; // 101 xor 101 = 000
        int e = 1 ^ 2; // 01 xor 10 = 11
        int f = 6 ^ 2; // 110 xor 010 = 100

        System.out.println(f);
        System.out.println(e);
        System.out.println(d);
    }
}
