package _01_shift;

public class Main {
    public static void main(String[] args) {

        System.out.println("Right Shift");
        int x = 5 >> 1;
        int y = 0b1101 >> 2;
        int w = 0b100101 >> 2;
        System.out.println(w);
        System.out.println(y);
        System.out.println(x);
        System.out.println("=================");
        System.out.println();
        System.out.println("=================");
        System.out.println("Left Shift");

        int a = 0b10011 << 1;
        int b = 0b101 << 3;

        System.out.println(b);
        System.out.println(a);

    }
}
