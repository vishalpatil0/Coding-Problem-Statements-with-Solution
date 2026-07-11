public class circular_queue {
    int arr[];
    int front, rear;

    circular_queue(int size) {
        arr = new int[size];
        front = rear = -1;
    }

    int getRear() {
        return (rear + 1) % arr.length;
    }

    void enque(int data) {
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

    Integer deque() {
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

    void display() {

        if (front == -1) {
            System.out.println("nothing to dislay");
            return;
        }
        int i = front;
        int newRear = getRear();

        do {
            System.out.printf("%s ->", arr[i]); 
            i = (i+1) % arr.length;
        } while(i != newRear);
        System.out.println();
    }

    public static void main(String[] args) {
        circular_queue queue = new circular_queue(5);
        queue.enque(12);
        queue.enque(13);
        queue.enque(14);
        queue.enque(15);
        queue.enque(16);
        queue.enque(17);
        queue.display();
        queue.deque();
        queue.deque();
        queue.deque();
        queue.deque();
        queue.enque(17);
        queue.enque(18);
        queue.enque(19);
        queue.enque(20);
        queue.enque(21);
        System.out.println("front: "+queue.front);
        System.out.println("rear: "+queue.rear);
        queue.display();
    }
}
