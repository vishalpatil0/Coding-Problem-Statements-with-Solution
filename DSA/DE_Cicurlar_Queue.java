public class DE_Cicurlar_Queue {
    int arr[];
    int front, rear;

    DE_Cicurlar_Queue(int size) {
        arr = new int[size];
        front = rear = -1;
    }

    int getRear() {
        return (rear + 1) % arr.length;
    }

    void insertFromRear(int data) {
        if (front == -1) {
            front++;
            arr[++rear] = data;
            return;
        }

        int newRear = getRear();
        if (newRear == front) {
            System.out.println("queue is full come back tomorrow");
            return;
        }

        arr[newRear] = data;
        rear = newRear;
    }

    void insertFromFront(int data) {
        if (front == -1) {
            front++;
            arr[++rear] = data;
            return;
        }

        int newFront = (front + (arr.length - 1)) % arr.length;
        if (newFront == rear) {
            System.out.println("queue is full");
            return;
        }

        arr[newFront] = data;
        front = newFront;
    }

    Integer deleteFromFront() {
        if (front == -1) {
            System.out.println("nothing to pop");
            return null;
        }

        int data = arr[front];
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % arr.length;
        }
        return data;
    }

    Integer deleteFromRear() {
        Integer data = null;

        if (front == -1) {
            System.out.println("nothing to delete");
            return null;
        }

        if (front == rear) {
            System.out.println("deleting last element");
            data = arr[front];
            front = rear = -1;
        } else {

            data = arr[rear];
            rear = (rear + (arr.length - 1)) % arr.length;
        }
        return data;
    }

    void display() {

        if (front == -1) {
            System.out.println("nothing to dislay");
            return;
        }
        int i = front;
        int newRear = getRear();

        do {
            System.out.printf("%s ->", arr[i]);
            i = (i + 1) % arr.length;
        } while (i != newRear);
        System.out.println();
    }

    public static void main(String[] args) {
        DE_Cicurlar_Queue queue = new DE_Cicurlar_Queue(5);
        queue.insertFromRear(12);
        queue.insertFromRear(13);
        queue.insertFromRear(14);
        queue.insertFromRear(15);
        queue.insertFromRear(16);
        queue.insertFromRear(17);
        queue.deleteFromFront();
        queue.display();
        queue.deleteFromRear();
        queue.display();
        queue.deleteFromFront();
        queue.deleteFromRear();
        queue.display();
        queue.deleteFromRear();
        queue.display();
        queue.insertFromFront(76);
        queue.insertFromFront(76);
        queue.insertFromFront(76);
        queue.insertFromFront(76);
        queue.display();
    }
}
