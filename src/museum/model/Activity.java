package museum.model;

import java.time.LocalDateTime;

/** One line in the activity history. */
public class Activity {

    private final LocalDateTime time;
    private final String description;

    public Activity(LocalDateTime time, String description) {
        this.time = time;
        this.description = description;
    }

    public LocalDateTime getTime() { return time; }
    public String getDescription() { return description; }
}
