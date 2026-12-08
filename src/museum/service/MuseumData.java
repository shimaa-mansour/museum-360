package museum.service;

import museum.ds.CircularQueue;
import museum.ds.LinkedQueue;
import museum.ds.SinglyLinkedList;
import museum.model.Artifact;
import museum.model.Hall;
import museum.model.RestorationRequest;
import museum.model.StorageRoom;
import museum.model.Visitor;

/**
 * Shared state of the whole app (one instance). Every page reads and changes data through here.
 * Do not change the fields without telling your teammate.
 */
public class MuseumData {

    public static final int MAX_HALLS = 10;
    public static final int MAX_STORAGE_ROOMS = 10;
    public static final int VISITOR_QUEUE_CAPACITY = 20;

    private static final MuseumData INSTANCE = new MuseumData();

    public static MuseumData get() {
        return INSTANCE;
    }

    // Menna
    private final SinglyLinkedList<Artifact> artifacts = new SinglyLinkedList<>();
    private final UndoManager undo = new UndoManager();

    // Shaimaa
    private final Hall[] halls = new Hall[MAX_HALLS];
    private int hallCount = 0;
    private final StorageRoom[] storageRooms = new StorageRoom[MAX_STORAGE_ROOMS];
    private int storageCount = 0;
    private final CircularQueue<Visitor> visitorQueue = new CircularQueue<>(VISITOR_QUEUE_CAPACITY);
    private final LinkedQueue<RestorationRequest> restorationQueue = new LinkedQueue<>();
    private final SinglyLinkedList<RestorationRequest> completedRestorations = new SinglyLinkedList<>();
    private int visitorsEnteredToday = 0;

    // ID counters (must be saved by FileStore so IDs never repeat)
    private int nextArtifactNo = 1;
    private int nextVisitorNo = 1;
    private int nextRequestNo = 1;

    private MuseumData() {
    }

    public SinglyLinkedList<Artifact> getArtifacts() { return artifacts; }
    public UndoManager getUndo() { return undo; }
    public CircularQueue<Visitor> getVisitorQueue() { return visitorQueue; }
    public LinkedQueue<RestorationRequest> getRestorationQueue() { return restorationQueue; }
    public SinglyLinkedList<RestorationRequest> getCompletedRestorations() { return completedRestorations; }

    public Hall[] getHalls() { return halls; }          // valid entries: 0 .. getHallCount()-1
    public int getHallCount() { return hallCount; }
    public StorageRoom[] getStorageRooms() { return storageRooms; }
    public int getStorageCount() { return storageCount; }

    public boolean addHall(Hall hall) {
        if (hallCount == halls.length) {
            return false;
        }
        halls[hallCount++] = hall;
        return true;
    }

    public boolean addStorageRoom(StorageRoom room) {
        if (storageCount == storageRooms.length) {
            return false;
        }
        storageRooms[storageCount++] = room;
        return true;
    }

    public int getVisitorsEnteredToday() { return visitorsEnteredToday; }
    public void addVisitorsEntered(int n) { visitorsEnteredToday += n; }

    public String nextArtifactId() { return String.format("A%03d", nextArtifactNo++); }
    public String nextVisitorId() { return String.format("V%03d", nextVisitorNo++); }
    public String nextRequestId() { return String.format("R%03d", nextRequestNo++); }

    // For FileStore only
    public int[] getCounters() { return new int[] {nextArtifactNo, nextVisitorNo, nextRequestNo}; }
    public void setCounters(int artifactNo, int visitorNo, int requestNo) {
        nextArtifactNo = artifactNo;
        nextVisitorNo = visitorNo;
        nextRequestNo = requestNo;
    }
}
