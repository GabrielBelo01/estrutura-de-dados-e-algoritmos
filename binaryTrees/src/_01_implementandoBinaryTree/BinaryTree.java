package _01_implementandoBinaryTree;

public class BinaryTree {

    private Node root;

    public BinaryTree() {
        this.root = null;
    }

    public void insert(int valor){
        if(root == null){
            root = new Node(valor);
        } else {
            insertRecursivo(valor, root);
        }

    }

    private void insertRecursivo(int valor, Node node){

        if(valor < node.getValor()){
            if(node.getEsquerda() == null){
               node.setEsquerda(new Node(valor));
            }
            else {
                insertRecursivo(valor, node.getEsquerda());
            }
        } else {
            if(node.getDireita() == null){
                node.setDireita(new Node(valor));
            }
            else {
                insertRecursivo(valor, node.getDireita());
            }
        }

    }

    public boolean buscar(int valor){
        return buscarRecursivo(valor, root);
    }

    private boolean buscarRecursivo(int valor, Node node){
        if(node == null) return false;
        if(node.getValor() == valor) return true;

        if(valor < node.getValor()){
            return buscarRecursivo(valor, node.getEsquerda());
        }
        return buscarRecursivo(valor, node.getDireita());
    }

}
