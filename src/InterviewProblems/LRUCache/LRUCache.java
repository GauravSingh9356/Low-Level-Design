package InterviewProblems.LRUCache;

import java.util.HashMap;
import java.util.Map;

public class LRUCache implements Cache {
    private static final class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node() {}

        Node (int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Node head = new Node();
    private final Node tail = new Node();
    private final Map<Integer, Node> cache = new HashMap<>();

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public int get(int key) {
        Node node = cache.get(key);
        if (node == null) return -1;
        moveToHead(node);
        return node.value;
    }

    @Override
    public void put(int key, int value) {
        if (capacity <=0) return;

        Node existing = cache.get(key);

        if (existing != null) {
            existing.value = value;
            moveToHead(existing);
            return;
        }

        Node node = new Node(key, value);
        cache.put(key, node);
        addToHead(node);

        if (cache.size() > capacity) {
            Node lru = removeTail();
            cache.remove(key);
        }
    }

    private void removeNode(Node node) {
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
    }

    private void addToHead(Node node) {
        // Head.next is null -> meaning there is no entry in the cache
        // Make sure head.next points to node and tail.prev points to node
        // And node prev and next points to head and tail
        if (head.next == null) {
            head.next = node;
            node.prev = head;
            tail.prev = node;
            node.next = tail;
            return;
        }

        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }

    private void moveToHead(Node node) {
        removeNode(node);
        addToHead(node);
    }

    private Node removeTail() {
        Node lru = tail.prev;
        removeNode(lru);
        return lru;
    }
}
