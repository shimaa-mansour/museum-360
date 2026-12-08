package museum.storage;

import museum.service.MuseumData;

/**
 * Owner: Menna
 * Local storage in plain text files inside the "data" folder, using java.io only.
 * Suggested files: artifacts.txt, stories.txt, halls.txt, placements.txt, storage.txt,
 * visitors.txt, restorations.txt, counters.txt
 * Use "|" between fields and escape "|" and new lines inside text (stories can contain them).
 */
public class FileStore {

    public static final String DATA_DIR = "data";

    /** Save everything. Called after each operation and when the window closes. */
    public static void save(MuseumData data) {
        throw new UnsupportedOperationException("TODO (Menna): FileStore.save");
    }

    /** Load everything. Return false if there are no saved files yet (first run). */
    public static boolean load(MuseumData data) {
        throw new UnsupportedOperationException("TODO (Menna): FileStore.load");
    }
}
