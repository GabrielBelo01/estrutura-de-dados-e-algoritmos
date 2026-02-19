package _03_invertendoLinkedList.util;

public class LinkedList<T> {
    private Node<T> inicio;
    private Node<T> fim;

    private int contador = 0;

    public void addInicio(T valor){
        Node<T> novoNode = new Node<>(valor);

        if (listaVazia(novoNode)) return;

        novoNode.setProximo(inicio);

        inicio = novoNode;
    }

    public void addFim(T valor){

        Node<T> novoNode = new Node<>(valor);

        if (listaVazia(novoNode)) return;

        fim.setProximo(novoNode);

        fim = novoNode;
    }


    public void inverterLista() {

        Node<T> noAtual = inicio;
        Node<T> noAnterior = null;

        fim = inicio;

        while (noAtual != null) {

            Node<T> proximoNo = noAtual.getProximo();

            noAtual.setProximo(noAnterior);

            noAnterior = noAtual;
            noAtual = proximoNo;
        }

        inicio = noAnterior;
    }



    @Override
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[");

       Node<T> p = inicio;
       while (p != null){
           sb.append(p.getValor() + " ");
           p = p.getProximo();
       }

       sb.append("]");

       return sb.toString();
    }

    private boolean listaVazia(Node<T> novoNode) {
        if(inicio == null){
            inicio = fim = novoNode;
            return true;
        }
        return false;
    }

}
