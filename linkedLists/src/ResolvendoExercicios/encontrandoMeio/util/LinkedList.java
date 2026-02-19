package ResolvendoExercicios.encontrandoMeio.util;

public class LinkedList<T> {
    private Node<T> inicio;

    public void adiciona(T valor) {
        Node<T> novoNodo = new Node<>(valor);

        novoNodo.setProximo(inicio);
        inicio = novoNodo;

    }

    public Node<T> encontrarMeio() {

        Node<T> ponteiroLento = inicio;
        Node<T> ponteiroRapido = inicio;

        while (ponteiroRapido != null && ponteiroRapido.getProximo() != null) {

            ponteiroLento = ponteiroLento.getProximo();
            ponteiroRapido = ponteiroRapido.getProximo().getProximo();
        }

        return ponteiroLento;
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
