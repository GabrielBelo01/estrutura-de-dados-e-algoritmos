package ResolvendoExercicios.mergearDuasLinkedList.app;

import ResolvendoExercicios.mergearDuasLinkedList.util.LinkedList;
import ResolvendoExercicios.mergearDuasLinkedList.util.Node;


public class Main {
    public static void main(String[] args) {

        LinkedList<Integer> linkedList1 = new LinkedList<>();
        LinkedList<Integer> linkedList2 = new LinkedList<>();

        linkedList1.adiciona(9);
        linkedList1.adiciona(7);
        linkedList1.adiciona(5);
        linkedList1.adiciona(3);


        linkedList2.adiciona(10);
        linkedList2.adiciona(8);
        linkedList2.adiciona(6);
        linkedList2.adiciona(4);
        linkedList2.adiciona(2);


        System.out.println(linkedList1);


        System.out.println(mergearDuasListas(linkedList1.getInicio(), linkedList2.getInicio()));
    }

    public static Node<Integer> mergearDuasListas(Node<Integer> lista1, Node<Integer> lista2){
        Node<Integer> inicioAuxiliar = new Node<>();
        Node<Integer> ponteiroPercorre = inicioAuxiliar;

        while (lista1 != null && lista2 != null){

            if(lista1.getValor() < lista2.getValor()){
                ponteiroPercorre.setProximo(lista1);
                lista1 = lista1.getProximo();
            }
            else {
                ponteiroPercorre.setProximo(lista2);
                lista2 = lista2.getProximo();
            }

            ponteiroPercorre = ponteiroPercorre.getProximo();

        }

        if(lista1!= null){
            ponteiroPercorre.setProximo(lista1);
        }
        if (lista2 != null){
            ponteiroPercorre.setProximo(lista2);
        }

        return inicioAuxiliar.getProximo();

    }


}

