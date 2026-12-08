public class IsStackFull {

    int[] stack;
    int top;
    int capacity;

    IsStackFull(int size) {
        stack = new int[size];
        capacity = size;
        top = -1;
    }

    boolean isFull() {
        return top == capacity - 1;
    }

    void push(int value) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }

        stack[++top] = value;
        System.out.println(value + " pushed");
    }

    public static void main(String[] args) {

        IsStackFull s = new IsStackFull(3);

        System.out.println("Is Full? " + s.isFull());

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println("Is Full? " + s.isFull());

        s.push(40);
    }
}