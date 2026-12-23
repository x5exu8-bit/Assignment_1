package assignment_1;

public class DoublyLinkedList<E> {
    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;

    public DoublyLinkedList() {
        header = new Node<>(null, null, null);
        trailer = new Node<>(header, null, null);
        header.setNext(trailer);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public E getFirst() {
        if (header.getNext() == trailer) return null;
        return header.getNext().getData();
    }

    public E getLast() {
        if (isEmpty()) return null;
        return trailer.getPrev().getData();
    }

    private void addBetween(Node<E> left, E data, Node<E> right) {
        Node<E> newNode = new Node<>(left, data, right);
        left.setNext(newNode);
        right.setPrev(newNode);
        size++;
    }

    public void addFirst(E data) {
        addBetween(header, data, header.getNext());
    }

    public void addLast(E data) {
        addBetween(trailer.getPrev(), data, trailer);
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node<E> temp = header.getNext();
        System.out.print("header <---> ");
        while (temp != trailer) {
            System.out.print(temp.getData() + " <---> ");
            temp = temp.getNext();
        }
        System.out.println("trailer");
    }

 /////////////////////////////////////////////////////////////////////////////////////////////////////////////////

                   // Question 11: Write a function to traverse a doubly linked list in reverse and print all the elements

    public void reverseTraversal() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        Node<E> temp = trailer.getPrev();
        System.out.print("trailer <---> ");
        while (temp != header) {
            System.out.print(temp.getData() + " <---> ");
            temp = temp.getPrev();
        }
        System.out.println("header");
    }

    class Node<E> {
        private Node<E> prev;
        private E data;
        private Node<E> next;

        public Node(Node<E> prev, E data, Node<E> next) {
            this.prev = prev;
            this.data = data;
            this.next = next;
        }

        public Node<E> getPrev() {
            return prev;
        }

        public void setPrev(Node<E> prev) {
            this.prev = prev;
        }

        public E getData() {
            return data;
        }

        public void setData(E data) {
            this.data = data;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> next) {
            this.next = next;
        }
    }
}

/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////