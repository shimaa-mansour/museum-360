package museum.model;

/** One historical story / note attached to an artifact (Time Capsule). */
public class Story {

    private String title;
    private String content;

    public Story(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    @Override
    public String toString() {
        return title;
    }
}
