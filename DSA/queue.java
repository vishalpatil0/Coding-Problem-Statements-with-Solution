public class queue<T> {
    private class Node<U> {
        U data;
        Node<U> next = null;

        Node(U data) {
            this.data = data;
        }

        Node(U data, Node<U> next) {
            this(data);
            this.next = next;
        }
    }

    private Node<T> head = null;
    private Node<T> tail = null;

    void enque(T data) {
        if (head == null) {
            head = new Node<>(data);
            tail = head;
        } else {
            Node<T> node = new Node<T>(data);
            tail.next = node;
            tail = node;
        }
    }

    T deque() {
        if (head == null) {
            System.out.println("queue is empty");
            return null;
        }
        Node<T> temp = head;
        head = head.next;
        return temp.data;
    }

    void display() {
        Node<T> trav = head;
        while (trav != null) {
            System.out.printf("%s -> ",trav.data);
            trav = trav.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        queue<Integer> queue = new queue<>();
        queue.enque(12);
        queue.enque(13);
        queue.enque(14);
        queue.enque(15);
        queue.display();
        queue.deque();
        queue.deque();
        queue.display();
    }
}