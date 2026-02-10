package java.org.example;

import java.util.HashMap;
import java.util.Map;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/9/28
 */
public class LRUCache{

    class Node{
        Node pre;
        Node next;
        Integer key;
        Integer value;

        public Node(Integer key, Integer value){
            this.key = key;
            this.value = value;
        }
    }

    public Node head;
    public Node tail;
    Map<Integer, Node> map;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        head.next = tail;
        tail.pre = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if(node!=null){
            moveToHead(node);
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if(node!=null){
            node.value = value;
            moveToHead(node);
        }else{
            node = new Node(key, value);
            map.put(key, node);
            addFirst(node);

            if(map.size() > capacity){
                Node removeNode = tail.pre;
                remove(removeNode);
                map.remove(removeNode.key);
            }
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
