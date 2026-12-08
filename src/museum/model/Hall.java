package museum.model;

/**
 * Owner: Shaimaa
 * An exhibition hall. Display positions are a 2D array: slots[row][col].
 * A null cell means the position is free. This is what prevents two artifacts in the same place.
 */
public class Hall {

    private final String id;
    private String name;
    private final Artifact[][] slots;

    public Hall(String id, String name, int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException("Rows and cols must be positive");
        }
        this.id = id;
        this.name = name;
        this.slots = new Artifact[rows][cols];
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getRows() { return slots.length; }
    public int getCols() { return slots[0].length; }

    /** Artifact at a position, or null. O(1). Validate row/col. */
    public Artifact getAt(int row, int col) {
        throw new UnsupportedOperationException("TODO (Shaimaa): Hall.getAt");
    }

    /** True if row/col are inside the hall and the cell is empty. O(1). */
    public boolean isFree(int row, int col) {
        throw new UnsupportedOperationException("TODO (Shaimaa): Hall.isFree");
    }

    /** Put the artifact at (row, col) if free. Return false if taken or out of range. O(1). */
    public boolean place(Artifact artifact, int row, int col) {
        throw new UnsupportedOperationException("TODO (Shaimaa): Hall.place");
    }

    /** Empty the cell and return the artifact that was there (or null). O(1). */
    public Artifact removeAt(int row, int col) {
        throw new UnsupportedOperationException("TODO (Shaimaa): Hall.removeAt");
    }

    /** Number of occupied cells. O(rows * cols). */
    public int countOccupied() {
        throw new UnsupportedOperationException("TODO (Shaimaa): Hall.countOccupied");
    }

    public int capacity() {
        return getRows() * getCols();
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
