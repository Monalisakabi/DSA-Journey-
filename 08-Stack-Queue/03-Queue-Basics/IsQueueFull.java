public class IsQueueFull {

    int[] queue;
    int front, rear, size;

    IsQueueFull(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    void enqueue(int value) {

        if (size == queue.length) {
            System.out.println("Queue is Full");
            return;
        }

        queue[++rear] = value;
        size++;

        System.out.println(value + " inserted");
    }

    void checkFull() {
        if (size == queue.length) {
            System.out.println("Queue is Full");
        } else {
            System.out.println("Queue is Not Full");
        }
    }

    void display() {
        System.out.print("Queue: ");

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        IsQueueFull q = new IsQueueFull(3);

        q.enqueue(10);
        q.enqueue(20);
        q.checkFull();

        q.enqueue(30);
        q.checkFull();

        q.enqueue(40);

        q.display();
    }
}