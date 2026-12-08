package museum.model;

import java.time.LocalDate;

/** A restoration request for an artifact. */
public class RestorationRequest {

    public enum Status { PENDING, IN_PROGRESS, DONE }

    private final String id;
    private final Artifact artifact;
    private String reason;
    private Status status = Status.PENDING;
    private final LocalDate createdOn;

    public RestorationRequest(String id, Artifact artifact, String reason, LocalDate createdOn) {
        this.id = id;
        this.artifact = artifact;
        this.reason = reason;
        this.createdOn = createdOn;
    }

    public String getId() { return id; }
    public Artifact getArtifact() { return artifact; }
    public String getReason() { return reason; }
    public Status getStatus() { return status; }
    public LocalDate getCreatedOn() { return createdOn; }
    public void setReason(String reason) { this.reason = reason; }
    public void setStatus(Status status) { this.status = status; }
}
