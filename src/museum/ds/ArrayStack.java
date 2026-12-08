package museum.ds;

/**
 * Owner: Menna
 * Stack implemented manually on an array (LIFO). Used for Undo.
 */
public class ArrayStack<T> {

    private Object[] data;
    private int top = -1; // index of the top element, -1 means empty

    public ArrayStack(int initialCapacity) {
        data = new Object[initialCapacity];
    }

    public ArrayStack() {
        this(16);
    }

    /** Push on top. O(1) (amortized: when full, copy into an array twice the size). */
    public void push(T item) {
        throw new UnsupportedOperationException("TODO (Menna): ArrayStack.push");
    }

    /** Remove and return the top element. O(1). Throw IllegalStateException if empty. */
    @SuppressWarnings("unchecked")
    public T pop() {
        throw new UnsupportedOperationException("TODO (Menna): ArrayStack.pop");
    }

    /** Return the top element without removing it. O(1). Throw IllegalStateException if empty. */
    @SuppressWarnings("unchecked")
    public T peek() {
        throw new UnsupportedOperationException("TODO (Menna): ArrayStack.peek");
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}
