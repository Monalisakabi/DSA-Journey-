public class DequeueOperation {

    int[] queue;
    int front, rear;

    DequeueOperation(int capacity) {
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

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println(queue[front] + " removed");
        front++;
    }

    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.print("Queue: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        DequeueOperation q = new DequeueOperation(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();
    }
}