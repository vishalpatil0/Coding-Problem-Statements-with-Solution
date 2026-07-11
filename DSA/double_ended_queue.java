public class double_ended_queue<T> {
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

    void pushRear(T data) {
        if (tail == null) {
            tail = new Node<>(data);
            head = tail;
        } else {
            Node<T> node = new Node<T>(data);
            tail.next = node;
            tail = node;
        }
    }

    void pushFront(T data) {
        if (head == null) {
            head = new Node<>(data);
            tail = head;
        } else {
            head = new Node<T>(data, head);
        }
    }

    T popFront() {
        if (head == null) {
            System.out.println("queue is empty");
            return null;
        }
        Node<T> temp = head;
        head = head.next;
        return temp.data;
    }

    T popRear() {
        if (tail == null) {
            System.out.println("queue is empty");
            return null;
        }
        Node<T> trav = head;
        while(trav.next != tail) {
            trav = trav.next;
        }
        tail = trav;
        trav = trav.next;
        tail.next = null;
        return trav.data;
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
        double_ended_queue<Integer> queue = new double_ended_queue<>();
        queue.pushFront(12);
        queue.pushFront(13);
        queue.pushFront(14);
        queue.pushFront(15);
        queue.display();
        queue.popRear();
        queue.display();
        queue.popFront();
    }
}