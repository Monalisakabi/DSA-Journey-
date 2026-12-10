public class QueueUsingArray {

    int[] queue;
    int front;
    int rear;
    int size;

    QueueUsingArray(int capacity) {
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

        rear++;
        queue[rear] = value;
        size++;

        System.out.println(value + " inserted");
    }

    void dequeue() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println(queue[front] + " removed");
        front++;
        size--;
    }

    void display() {
        if (size == 0) {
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

        QueueUsingArray q = new QueueUsingArray(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();

        q.display();
    }
}