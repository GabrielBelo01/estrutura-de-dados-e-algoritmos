package _03_MergeSort.util;

public class LinkedList<T>{

    public Nodo<T> head;

    public void adicionar(T valor){
        Nodo<T> nodo = new Nodo<>(valor);

       nodo.setProximo(head);
       head = nodo;

    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("[");
        Nodo<T> inicio = head;
        while (inicio!=null){

            sb.append(inicio.getValor() + " ");
            inicio = inicio.getProximo();
        }
        sb.append("]");

        return sb.toString();
    }

}
