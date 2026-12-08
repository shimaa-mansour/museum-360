package museum.ds;

import java.util.function.Consumer;

/**
 * Owner: Shaimaa
 * Circular Queue implemented manually on a fixed-size array.
 * Used for: visitor entrance queue (the waiting area has a fixed capacity).
 * Indexes wrap around with: (index + 1) % capacity
 */
public class CircularQueue<T> {

    private final Object[] data;
    private int front = 0;  // index of the first element
    private int rear = -1;  // index of the last element
    private int count = 0;  // number of elements

    public CircularQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        data = new Object[capacity];
    }

    /** Add at the rear. O(1). Return false (do not add) if the queue is full. */
    public boolean enqueue(T item) {
        throw new UnsupportedOperationException("TODO (Shaimaa): CircularQueue.enqueue");
    }

    /** Remove from the front. O(1). Throw IllegalStateException if empty. */
    @SuppressWarnings("unchecked")
    public T dequeue() {
        throw new UnsupportedOperationException("TODO (Shaimaa): CircularQueue.dequeue");
    }

    /** Front element without removing. O(1). Throw IllegalStateException if empty. */
    @SuppressWarnings("unchecked")
    public T peek() {
        throw new UnsupportedOperationException("TODO (Shaimaa): CircularQueue.peek");
    }

    /** Traverse from front, count elements, wrapping around. O(n). */
    public void forEach(Consumer<T> action) {
        throw new UnsupportedOperationException("TODO (Shaimaa): CircularQueue.forEach");
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public int size() {
        return count;
    }

    public int capacity() {
        return data.length;
    }
}
