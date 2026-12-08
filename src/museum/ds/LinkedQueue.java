package museum.ds;

import java.util.function.Consumer;

/**
 * Owner: Shaimaa
 * Queue implemented manually on linked nodes (FIFO, unlimited size).
 * Used for: restoration requests, processed in order of arrival.
 */
public class LinkedQueue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front; // dequeue from here
    private Node<T> rear;  // enqueue here
    private int size;

    /** Add at the rear. O(1). */
    public void enqueue(T item) {
        throw new UnsupportedOperationException("TODO (Shaimaa): LinkedQueue.enqueue");
    }

    /** Remove from the front. O(1). Throw IllegalStateException if empty. Set rear = null when the queue becomes empty. */
    public T dequeue() {
        throw new UnsupportedOperationException("TODO (Shaimaa): LinkedQueue.dequeue");
    }

    /** Look at the front without removing. O(1). Throw IllegalStateException if empty. */
    public T peek() {
        throw new UnsupportedOperationException("TODO (Shaimaa): LinkedQueue.peek");
    }

    /** Traverse from front to rear (to show the queue in a table). O(n). */
    public void forEach(Consumer<T> action) {
        throw new UnsupportedOperationException("TODO (Shaimaa): LinkedQueue.forEach");
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
