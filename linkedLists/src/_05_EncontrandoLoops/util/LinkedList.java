package _05_EncontrandoLoops.util;

public class LinkedList<T> {
    private Node<T> inicio;
    private Node<T> fim;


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


    public Node<T> encontrandoMeio(){
        Node<T> ahead = inicio;

        while(ahead != null && ahead.getProximo() != null){
           ahead = ahead.getProximo().getProximo();
           inicio = inicio.getProximo();
        }

        return inicio;
    }

    public boolean existeLoop(){
        Node<T> devagar = inicio;
        Node<T> rapido = inicio;

        while(rapido != null && rapido.getProximo() != null){
            devagar = devagar.getProximo();
            rapido = rapido.getProximo().getProximo();

            if(devagar == rapido){
                return true;
            }
        }
        return false;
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
