package java.org.example.time2;

import java.util.HashMap;
import java.util.Map;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/12/9
 */
public class LRUCache {

    class Node {
        Node pre;
        Node next;
        Integer key;
        Integer value;

        public Node(Integer key, Integer value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private Node head;
    private Node tail;
    private Map<Integer, Node> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.pre = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if(node==null){
            return -1;
        }else{
            moveToHead( node);
            return node.value;
        }
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if(node==null){
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            addFirst(newNode);
            if(map.size()>capacity){
                Node removeNode = tail.pre;
                remove(removeNode);
                map.remove(removeNode.key);
            }
        }else{
            node.value = value;
            moveToHead(node);
        }
    }

    private void moveToHead(Node node){
        remove(node);
        addFirst(node);
    }

    private void remove(Node node){
        node.next.pre = node.pre;
        node.pre.next = node.next;
        node.next = null;
        node.pre = null;
    }

    private void addFirst(Node node){
        node.next = head.next;
        node.pre = head;
        head.next.pre = node;
        head.next = node;
    }
}
