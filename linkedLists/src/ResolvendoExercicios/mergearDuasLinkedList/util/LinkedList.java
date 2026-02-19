package ResolvendoExercicios.mergearDuasLinkedList.util;

public class LinkedList<T> {
    private Node<T> inicio;

    public void adiciona(T valor) {
        Node<T> novoNodo = new Node<>(valor);

        novoNodo.setProximo(inicio);
        inicio = novoNodo;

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

    public Node<T> getInicio() {
        return inicio;
    }
}
