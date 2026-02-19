package _01_implementandoDoublyLinkedList;

public class Main {
    public static void main(String[] args) {

        DoublyLinkedList<Integer> doublyLinkedList = new DoublyLinkedList<>();

        doublyLinkedList.adicionaInicio(5);
        doublyLinkedList.adicionaInicio(4);
        doublyLinkedList.adicionaInicio(3);
        doublyLinkedList.adicionaInicio(2);
        doublyLinkedList.adicionaInicio(1);
        System.out.println(doublyLinkedList);

        doublyLinkedList.adicionaFim(6);
        doublyLinkedList.adicionaFim(7);
        doublyLinkedList.adicionaFim(8);
        doublyLinkedList.adicionaFim(9);
        doublyLinkedList.adicionaFim(10);
        System.out.println(doublyLinkedList);

        doublyLinkedList.removeFim();
        System.out.println(doublyLinkedList);
        System.out.println(doublyLinkedList.getFim());

        doublyLinkedList.removeInicio();
        System.out.println(doublyLinkedList);
        System.out.println(doublyLinkedList.getInicio());

        System.out.println(doublyLinkedList.removeFim());
        System.out.println(doublyLinkedList.removeFim());
        System.out.println(doublyLinkedList.removeFim());

        System.out.println(doublyLinkedList.removeInicio());
        System.out.println(doublyLinkedList);

    }
}
