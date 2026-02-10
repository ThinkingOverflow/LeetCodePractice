package java.org.example.time2;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 类描述
 *
 * @author ThinkingOverflow
 * @date 2025/12/21
 */
public class MinStack {

    Deque<Integer> xStack;
    Deque<Integer> minStack;

    public MinStack() {
        xStack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    public void push(int val) {
        xStack.push(val);
        minStack.push(minStack.isEmpty()? val :Math.min(minStack.peek(), val));
    }

    public void pop() {
        xStack.pop();
        minStack.pop();
    }

    public int top() {
        return xStack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}
