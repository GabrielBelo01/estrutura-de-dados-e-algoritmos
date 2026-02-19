package _03_MergeSort.app;

import _03_MergeSort.util.LinkedList;
import _03_MergeSort.util.Nodo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.adicionar(1);
        linkedList.adicionar(3);
        linkedList.adicionar(2);
        linkedList.adicionar(6);
        linkedList.adicionar(4);
        linkedList.adicionar(5);
        imprimirLinkedList(linkedList.head);

        linkedList.head = mergeSort(linkedList.head);

        imprimirLinkedList(linkedList.head);




    }

    public static Nodo<Integer> encontrarMeio(Nodo<Integer> inicio){
       Nodo<Integer> devagar = inicio;
       Nodo<Integer> rapido = inicio.getProximo();

       while(rapido != null && rapido.getProximo() != null){
           rapido = rapido.getProximo().getProximo();
           devagar = devagar.getProximo();
       }

       return devagar;
    }

    public static Nodo<Integer> mesclarDuasLinkedList(Nodo<Integer> list1, Nodo<Integer> list2){
        Nodo<Integer> inicioAuxiliar = new Nodo<>();
        Nodo<Integer> ponteiroPercorre = inicioAuxiliar;


        while (list1 != null && list2 != null){

            if(list1.getValor() < list2.getValor()){
                ponteiroPercorre.setProximo(list1);
                list1 = list1.getProximo();
            }
            else {
                ponteiroPercorre.setProximo(list2);
                list2 = list2.getProximo();
            }

            ponteiroPercorre = ponteiroPercorre.getProximo();
        }

        if(list1 == null){
            ponteiroPercorre.setProximo(list2);
        }

        if(list2 == null){
            ponteiroPercorre.setProximo(list1);
        }

        return inicioAuxiliar.getProximo();
    }

    public static Nodo<Integer> mergeSort(Nodo<Integer> head) {

        // se lista vazia ou só 1 nó → já está ordenada
        if (head == null || head.getProximo() == null) {
            return head;
        }

        Nodo<Integer> meio = encontrarMeio(head);
        Nodo<Integer> depoisDoMeio = meio.getProximo();

        meio.setProximo(null); // separa em duas listas

        Nodo<Integer> esquerda = mergeSort(head);
        Nodo<Integer> direita = mergeSort(depoisDoMeio);

        return mesclarDuasLinkedList(esquerda, direita);
    }

    public static void imprimirLinkedList(Nodo<Integer> head) {

        List<Integer> resultado = new ArrayList<>();
        Nodo<Integer> atual = head;

        while (atual != null) {
            resultado.add(atual.getValor());
            atual = atual.getProximo();
        }

        System.out.println(resultado);
    }


}
