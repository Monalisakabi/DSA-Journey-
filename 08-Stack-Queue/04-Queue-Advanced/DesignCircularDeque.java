public class DesignCircularDeque {

    private int[] deque;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public DesignCircularDeque(int k) {
        capacity = k;
        deque = new int[k];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }

        front = (front - 1 + capacity) % capacity;
        deque[front] = value;

        if (size == 0) {
            rear = front;
        }

        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }

        rear = (rear + 1) % capacity;
        deque[rear] = value;

        if (size == 0) {
            front = rear;
        }

        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }

        front = (front + 1) % capacity;
        size--;

        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }

        rear = (rear - 1 + capacity) % capacity;
        size--;

        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : deque[front];
    }

    public int getRear() {
        return isEmpty() ? -1 : deque[rear];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public static void main(String[] args) {

        DesignCircularDeque deque = new DesignCircularDeque(3);

        System.out.println("Insert Front 10: " + deque.insertFront(10));
        System.out.println("Insert Last 20: " + deque.insertLast(20));
        System.out.println("Insert Last 30: " + deque.insertLast(30));

        System.out.println("Front: " + deque.getFront());
        System.out.println("Rear: " + deque.getRear());

        System.out.println("Is Full: " + deque.isFull());

        System.out.println("Delete Front: " + deque.deleteFront());

        System.out.println("New Front: " + deque.getFront());
        System.out.println("Is Empty: " + deque.isEmpty());
    }
}
