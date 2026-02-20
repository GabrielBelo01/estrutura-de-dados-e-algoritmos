package _01_implementandoBinaryTree;

public class Main {
    public static void main(String[] args) {

        BinaryTree binaryTree = new BinaryTree();

        int[] valoresParaInserir = {10, 5, 15, 3, 7, 12, 18};
        for (int v : valoresParaInserir) {
            binaryTree.insert(v);
        }

        System.out.println(binaryTree.buscar(7));
        System.out.println(binaryTree.buscar(14));
        System.out.println(binaryTree.buscar(10));
        System.out.println(binaryTree.buscar(18));
    }
}
