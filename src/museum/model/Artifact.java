package museum.model;

import museum.ds.SinglyLinkedList;

/** A museum artifact. Its stories (Time Capsule) are kept in its own linked list. */
public class Artifact {

    public enum Condition { EXCELLENT, GOOD, FAIR, POOR, CRITICAL }

    public enum LocationType { NONE, HALL, STORAGE, RESTORATION }

    private final String id;
    private String name;
    private String civilization;
    private String era;
    private String category;
    private Condition condition;

    // Where the artifact is now. Example: HALL + "H1:2:3" (hall H1, row 2, col 3) or STORAGE + "S1:5"
    private LocationType locationType = LocationType.NONE;
    private String locationRef = "";

    private final SinglyLinkedList<Story> stories = new SinglyLinkedList<>();

    public Artifact(String id, String name, String civilization, String era, String category, Condition condition) {
        this.id = id;
        this.name = name;
        this.civilization = civilization;
        this.era = era;
        this.category = category;
        this.condition = condition;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCivilization() { return civilization; }
    public String getEra() { return era; }
    public String getCategory() { return category; }
    public Condition getCondition() { return condition; }
    public LocationType getLocationType() { return locationType; }
    public String getLocationRef() { return locationRef; }
    public SinglyLinkedList<Story> getStories() { return stories; }

    public void setName(String name) { this.name = name; }
    public void setCivilization(String civilization) { this.civilization = civilization; }
    public void setEra(String era) { this.era = era; }
    public void setCategory(String category) { this.category = category; }
    public void setCondition(Condition condition) { this.condition = condition; }

    public void setLocation(LocationType type, String ref) {
        this.locationType = type;
        this.locationRef = ref == null ? "" : ref;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
