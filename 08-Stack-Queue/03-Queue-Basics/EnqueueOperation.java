public class EnqueueOperation {

    int[] queue;
    int front, rear, size;

    EnqueueOperation(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    void enqueue(int value) {

        if (rear == queue.length - 1) {
            System.out.println("Queue is Full");
            return;
        }

        rear++;
        queue[rear] = value;
        size++;

        System.out.println(value + " inserted");
    }

    void display() {
        System.out.print("Queue: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        EnqueueOperation q = new EnqueueOperation(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();
    }
}