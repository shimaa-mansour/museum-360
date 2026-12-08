package museum.ds;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Owner: Menna
 * Singly Linked List implemented manually (no java.util collections).
 * Used for: artifacts list, stories of each artifact (Time Capsule), activity history.
 */
public class SinglyLinkedList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Adds at the end. O(1) because we keep a tail pointer. */
    public void addLast(T item) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.addLast");
    }

    /** Adds at the beginning. O(1). */
    public void addFirst(T item) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.addFirst");
    }

    /** Removes the first node whose data equals item. O(n). Remember to fix tail if the last node is removed. */
    public boolean remove(T item) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.remove");
    }

    /** Linear search: returns the first element that matches, or null. O(n). */
    public T find(Predicate<T> condition) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.find");
    }

    /** Returns the element at index (0-based). O(n). Throw IndexOutOfBoundsException if invalid. */
    public T get(int index) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.get");
    }

    /** Traversal from head to tail. O(n). */
    public void forEach(Consumer<T> action) {
        throw new UnsupportedOperationException("TODO (Menna): SinglyLinkedList.forEach");
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}
