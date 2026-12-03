/*
 * LRU Cache Using HashMap and Doubly Linked List
 * Problem:
 * Design a Least Recently Used (LRU) Cache supporting get(key) and put(key, value)
 * operations in O(1) average time complexity.
 *
 * Approach:
 * 1. Use a HashMap<Integer, Node> for O(1) lookup by key.
 * 2. Maintain a Doubly Linked List with dummy head and tail nodes to track recency:
 *    - Most recently used items sit right after head.
 *    - Least recently used items sit right before tail.
 * 3. On get(key): move the node to the front and return its value (or -1 if missing).
 * 4. On put(key, value): update existing node and move to front, or insert a new node
 *    at the front and evict tail.prev if capacity is exceeded.
 *
 * Time Complexity: O(1) for both get and put
 * Space Complexity: O(capacity)
 *
 * Name: Utakarsh Jain
 * Date: 08/10/2026
 */

import java.util.HashMap;
import java.util.Map;

public class LRUCacheHashMap {

    // Doubly linked list node storing key-value pair
    private static class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> cache;
    private final Node head; // dummy head (most recent side)
    private final Node tail; // dummy tail (least recent side)

    public LRUCacheHashMap(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;
    }

    // Remove a node from its current position in the linked list
    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Insert a node right after dummy head (marks it as most recently used)
    private void insertAtFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // Retrieve value by key and mark node as recently used
    public int get(int key) {
        if (!cache.containsKey(key)) {
            return -1;
        }
        Node node = cache.get(key);
        removeNode(node);
        insertAtFront(node);
        return node.value;
    }

    // Insert or update key-value pair in cache
    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            Node existing = cache.get(key);
            existing.value = value;
            removeNode(existing);
            insertAtFront(existing);
        } else {
            if (cache.size() == capacity) {
                Node lru = tail.prev; // evict least recently used node
                removeNode(lru);
                cache.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            cache.put(key, newNode);
            insertAtFront(newNode);
        }
    }

    public static void main(String[] args) {
        LRUCacheHashMap lru = new LRUCacheHashMap(2);
        lru.put(1, 10);
        lru.put(2, 20);
        System.out.println("get(1): " + lru.get(1)); // returns 10, key 2 becomes LRU
        lru.put(3, 30);                              // evicts key 2
        System.out.println("get(2): " + lru.get(2)); // returns -1 (evicted)
        System.out.println("get(3): " + lru.get(3)); // returns 30
    }
}
