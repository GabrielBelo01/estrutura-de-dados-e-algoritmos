package ResolvendoExercicios.encontrandoMeio.app;

import ResolvendoExercicios.encontrandoMeio.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.adiciona(1);
        linkedList.adiciona(2);
        linkedList.adiciona(3);
        linkedList.adiciona(4);
        linkedList.adiciona(5);
        linkedList.adiciona(6);
        linkedList.adiciona(7);
        linkedList.adiciona(8);
        linkedList.adiciona(9);
        linkedList.adiciona(10);
        System.out.println(linkedList);

        System.out.println(linkedList.encontrarMeio());


    }
}
