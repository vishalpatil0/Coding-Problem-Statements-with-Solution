public class single_pointer_queue<T> {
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

    private Node<T> rear = null;

    void pushRear(T data) {
        if (rear == null) {
            rear = new Node<>(data);
            rear.next = rear;
        } else {
            Node<T> node = new Node<T>(data, rear.next);
            rear.next = node;
            rear = node;
        }
    }

    void pushFront(T data) {
        if (rear == null) {
            rear = new Node<>(data);
            rear.next = rear;
        } else {
            rear.next = new Node<T>(data, rear.next);
        }
    }

    T popFront() {
        if (rear == null) {
            System.out.println("queue is empty");
            return null;
        }
        if (rear.next == rear) {
            T data = rear.data;
            rear = null;
            return data;
        }

        Node<T> temp = rear.next;
        rear.next = rear.next.next;
        return temp.data;
    }

    T popRear() {
        if (rear == null) {
            System.out.println("queue is empty");
            return null;
        }

        if (rear.next == rear) {
            System.out.println("last element getting popped\n");
            T data = rear.data;
            rear = null;
            return data;
        }

        Node<T> trav = rear.next;
        while(trav.next != rear) {
            trav = trav.next;
        }
        rear = trav;
        trav = trav.next;
        rear.next = rear.next.next;
        trav.next = null;
        return trav.data;
    }

    void display() {
        if (rear == null) return;
        Node<T> trav = rear.next;
        do {
            System.out.printf("%s -> ",trav.data);
            trav = trav.next;
        } while (trav != rear.next);
        System.out.println();
    }

    public static void main(String[] args) {
        single_pointer_queue<Integer> queue = new single_pointer_queue<>();
        queue.pushFront(12);
        queue.pushFront(13);
        queue.pushFront(14);
        queue.pushFront(15);
        queue.display();
        queue.popRear();
        queue.display();
        queue.popFront();
        queue.display();
        queue.pushRear(99);
        queue.pushRear(98);
        queue.display();
        queue.popFront();
        queue.popRear();
        queue.popFront();
        queue.popRear();
        queue.display();
        // queue.popRear();
        // queue.display();
    }
}