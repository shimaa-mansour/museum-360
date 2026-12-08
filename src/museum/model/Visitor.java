package museum.model;

/** A visitor or a visitor group waiting to enter. */
public class Visitor {

    private final String id;
    private String name;
    private int groupSize;

    public Visitor(String id, String name, int groupSize) {
        if (groupSize <= 0) {
            throw new IllegalArgumentException("Group size must be positive");
        }
        this.id = id;
        this.name = name;
        this.groupSize = groupSize;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getGroupSize() { return groupSize; }
    public void setName(String name) { this.name = name; }
    public void setGroupSize(int groupSize) { this.groupSize = groupSize; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + groupSize + ")";
    }
}
