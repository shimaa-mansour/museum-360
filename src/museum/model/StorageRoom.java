package museum.model;

/**
 * Owner: Shaimaa
 * A storage room with a fixed number of shelves: a 1D array. A null cell means the shelf is free.
 */
public class StorageRoom {

    private final String id;
    private String name;
    private final Artifact[] shelves;

    public StorageRoom(String id, String name, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.id = id;
        this.name = name;
        this.shelves = new Artifact[capacity];
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int capacity() { return shelves.length; }

    /** Artifact on a shelf, or null. O(1). */
    public Artifact getAt(int index) {
        throw new UnsupportedOperationException("TODO (Shaimaa): StorageRoom.getAt");
    }

    /** Put the artifact on the first free shelf. Return the shelf index, or -1 if full. O(n). */
    public int store(Artifact artifact) {
        throw new UnsupportedOperationException("TODO (Shaimaa): StorageRoom.store");
    }

    /** Empty a shelf and return what was there (or null). O(1). */
    public Artifact removeAt(int index) {
        throw new UnsupportedOperationException("TODO (Shaimaa): StorageRoom.removeAt");
    }

    /** Number of occupied shelves. O(n). */
    public int countOccupied() {
        throw new UnsupportedOperationException("TODO (Shaimaa): StorageRoom.countOccupied");
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
