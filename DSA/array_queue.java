public class array_queue {
    int arr[];
    int front,rear;

    array_queue(int size) {
        arr = new int[size];
        front = rear = -1;
    }

    void enque(int data) {
        if (rear + 1 == arr.length) {
            System.out.println("queue is full come back tomorrow");
            return;
        }

        if (front == -1) {
            front++;
        }
        arr[++rear] = data;
    } 

    Integer deque() {
        if (front == -1) {
            System.out.println("nothing to pop");
            return null;
        }
        int data = arr[front];
        if (front + 1 > rear) {
            front = rear = -1;
        } else {
            front++;
        }
        return data;
    }

    void display() {
        if (front == -1) {
            System.out.println("nothing to dislay");
            return;
        }
        for(int i = front; i <= rear; i++) {
            System.out.printf("%s ->",arr[i]);
        }
        System.out.println();
    }


    public static void main(String[] args) {
        array_queue queue = new array_queue(10);
        queue.enque(12);
        queue.enque(13);
        queue.enque(14);
        queue.enque(15);
        queue.display();
        queue.deque();
        queue.deque();
        queue.deque();

        queue.display();
    }
}
