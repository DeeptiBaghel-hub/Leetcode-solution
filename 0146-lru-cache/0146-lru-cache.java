
import java.util.*;

class LRUCache {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> map;
    Node head, tail;
    int capacity;

    LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    private void removeNode(Node node) {
        Node prevNode = node.prev;
        Node nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }

    private void addAfterHead(Node node) {
        Node nextNode = head.next;

        node.next = nextNode;
        node.prev = head;

        head.next = node;
        nextNode.prev = node;
    }

    private void moveToHead(Node node) {
        removeNode(node);
        addAfterHead(node);
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);
        moveToHead(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.value = value;
            moveToHead(node);
            return;
        }

        Node newNode = new Node(key, value);

        map.put(key, newNode);
        addAfterHead(newNode);

        if (map.size() > capacity) {
            Node lru = tail.prev;

            removeNode(lru);
            map.remove(lru.key);
        }
    }
}
