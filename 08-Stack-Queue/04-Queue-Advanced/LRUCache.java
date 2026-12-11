import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;

    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        cache = new HashMap<>();

        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtFront(Node node) {
        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }

        Node node = cache.get(key);

        remove(node);
        insertAtFront(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (cache.containsKey(key)) {
            Node node = cache.get(key);

            node.value = value;
            remove(node);
            insertAtFront(node);
            return;
        }

        if (cache.size() == capacity) {
            Node leastUsed = tail.prev;

            remove(leastUsed);
            cache.remove(leastUsed.key);
        }

        Node newNode = new Node(key, value);

        insertAtFront(newNode);
        cache.put(key, newNode);
    }

    public static void main(String[] args) {

        LRUCache lru = new LRUCache(2);

        lru.put(1, 10);
        lru.put(2, 20);

        System.out.println("Get 1: " + lru.get(1));

        lru.put(3, 30);

        System.out.println("Get 2: " + lru.get(2));
        System.out.println("Get 3: " + lru.get(3));

        lru.put(4, 40);

        System.out.println("Get 1: " + lru.get(1));
        System.out.println("Get 3: " + lru.get(3));
        System.out.println("Get 4: " + lru.get(4));
    }
}
