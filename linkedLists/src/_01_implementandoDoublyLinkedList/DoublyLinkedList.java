package _01_implementandoDoublyLinkedList;

public class DoublyLinkedList<T> {
    private Nodo<T> inicio;
    private Nodo<T> fim;

    public void adicionaInicio(T valor){
        Nodo<T> novoNode = new Nodo<>(valor);

        if(inicio == null){
            inicio = novoNode;
            fim = novoNode;
            return;
        }

        novoNode.setProximo(inicio);
        inicio.setAnterior(novoNode);

        inicio = novoNode;
    }

    public void adicionaFim(T valor){
        Nodo<T> novoNode = new Nodo<>(valor);

        if(inicio == null){
            inicio = novoNode;
            fim = novoNode;
            return;
         }

        novoNode.setAnterior(fim);
        fim.setProximo(novoNode);

        fim = novoNode;
    }

    public Nodo<T> removeFim(){

        if(inicio == null){
            return null;
        }

        if(inicio == fim){
            inicio = null;
            fim = null;
            return null;
        }


        Nodo<T> nodoParaRemover = fim;

        fim = fim.getAnterior();
        fim.setProximo(null);
        nodoParaRemover.setAnterior(null);

        return nodoParaRemover;
    }

    public Nodo<T> removeInicio(){
        if(inicio == null ){
            return null;
        }

        if(inicio == fim){
            inicio = null;
            fim = null;
            return null;
        }


        Nodo<T> nodoParaRemover = inicio;

        inicio = inicio.getProximo();
        inicio.setAnterior(null);
        nodoParaRemover.setProximo(null);

        return nodoParaRemover;
    }



    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Nodo<T> atual = inicio;
        while (atual != null) {
            sb.append(atual.getValor());
            atual = atual.getProximo();
            if (atual != null) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public Nodo<T> getInicio() {
        return inicio;
    }

    public Nodo<T> getFim() {
        return fim;
    }
}
