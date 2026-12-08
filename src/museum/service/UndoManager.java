package museum.service;

import museum.ds.ArrayStack;
import museum.ds.SinglyLinkedList;
import museum.model.Activity;

/**
 * Owner: Menna
 * Undo uses a Stack (LIFO): the last operation is the first one undone.
 * History uses a separate linked list so the full log stays visible even after an undo.
 * Note: the undo stack is not saved to disk, so it starts empty every time the app opens.
 */
public class UndoManager {

    private final ArrayStack<UndoableAction> undoStack = new ArrayStack<>();
    private final SinglyLinkedList<Activity> history = new SinglyLinkedList<>();

    /** Push the action on the stack and add an Activity to the history. */
    public void record(UndoableAction action) {
        throw new UnsupportedOperationException("TODO (Menna): UndoManager.record");
    }

    /** Write a history line for an operation that cannot be undone (e.g. visitor entered). */
    public void log(String description) {
        throw new UnsupportedOperationException("TODO (Menna): UndoManager.log");
    }

    /** Pop the last action, call undo(), add "Undo: ..." to the history. Return false if nothing to undo. */
    public boolean undo() {
        throw new UnsupportedOperationException("TODO (Menna): UndoManager.undo");
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public SinglyLinkedList<Activity> getHistory() {
        return history;
    }
}
