package implementaciones;

import java.util.LinkedList;

public class LinkedListStack<T> {
    private LinkedList<T> stack = new LinkedList<>();

    public void push(T item) {
        stack.addFirst(item);
    }

    public T pop() {
        return stack.removeFirst();
    }

    public boolean empty() {
        return stack.isEmpty();
    }
}

