package java.org.example.time2;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/12/9
 */
public class LRUCache1 extends LinkedHashMap<Integer, Integer> {
    private final int capacity;
    public LRUCache1(int capacity) {
        super(capacity,0.75f,true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest){
        return size()>capacity;
    }

    public Integer get(Integer key) {
        return super.getOrDefault(key, null);
    }

    public void put(int key, int value) {
        super.put(key, value);
    }
}
