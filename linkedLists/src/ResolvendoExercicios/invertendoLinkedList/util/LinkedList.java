package ResolvendoExercicios.invertendoLinkedList.util;

public class LinkedList<T> {
    private Node<T> inicio;

    public void adiciona(T valor) {
        Node<T> novoNodo = new Node<>(valor);

        novoNodo.setProximo(inicio);
        inicio = novoNodo;

    }

    public void inverteLista(){
        Node<T> anterior = null;

        while(inicio != null){
            Node<T> nodoProximo = inicio.getProximo();

            inicio.setProximo(anterior);

            anterior = inicio;
            inicio = nodoProximo;

        }

        //
        inicio = anterior;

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

}
