package _05_EncontrandoLoops.app;

import _05_EncontrandoLoops.util.LinkedList;

public class Main {
    public static void main(String[] args) {

        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.addInicio(10);
        linkedList.addInicio(9);
        linkedList.addInicio(8);
        linkedList.addInicio(7);
        linkedList.addInicio(6);
        linkedList.addInicio(5);
        linkedList.addInicio(4);
        linkedList.addInicio(3);
        linkedList.addInicio(2);
        linkedList.addInicio(1);
        linkedList.addInicio(1);

        System.out.println(linkedList);

        linkedList.inverterLista();
        System.out.println(linkedList);

        linkedList.inverterLista();
        System.out.println(linkedList);

        boolean resposta = linkedList.existeLoop();
        System.out.println(resposta);


    }
}
