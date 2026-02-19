package ResolvendoExercicios.invertendoLinkedList.app;

import ResolvendoExercicios.invertendoLinkedList.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.adiciona(1);
        linkedList.adiciona(2);
        linkedList.adiciona(3);
        linkedList.adiciona(4);
        System.out.println(linkedList);

        linkedList.inverteLista();
        System.out.println(linkedList);
    }
}
