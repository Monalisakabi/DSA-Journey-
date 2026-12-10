public class PeekOperation {

    int[] queue;
    int front, rear;

    PeekOperation(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
    }

    void enqueue(int value) {
        if (rear == queue.length - 1) {
            System.out.println("Queue is Full");
            return;
        }

        queue[++rear] = value;
    }

    void peek() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println("Front element: " + queue[front]);
    }

    void display() {
        System.out.print("Queue: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        PeekOperation q = new PeekOperation(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.peek();

        q.display();
    }
}