package museum.storage;

import museum.model.Artifact;
import museum.model.Artifact.Condition;
import museum.model.Hall;
import museum.model.StorageRoom;
import museum.model.Story;
import museum.service.MuseumData;

/** Demo data used on the first run (when there are no saved files). */
public class SampleData {

    public static void seed(MuseumData data) {
        data.addHall(new Hall("H1", "Royal Hall", 3, 4));
        data.addHall(new Hall("H2", "Daily Life Hall", 3, 3));
        data.addStorageRoom(new StorageRoom("S1", "Main Storage", 12));
        data.addStorageRoom(new StorageRoom("S2", "Fragile Items Storage", 6));

        add(data, "Golden Funerary Mask", "Ancient Egyptian", "New Kingdom", "Funerary", Condition.EXCELLENT);
        add(data, "Narmer Palette", "Ancient Egyptian", "Early Dynastic", "Ceremonial", Condition.GOOD);
        add(data, "Seated Scribe Statue", "Ancient Egyptian", "Old Kingdom", "Statue", Condition.GOOD);
        add(data, "Canopic Jar", "Ancient Egyptian", "Middle Kingdom", "Funerary", Condition.FAIR);
        add(data, "Scarab Amulet", "Ancient Egyptian", "New Kingdom", "Jewelry", Condition.EXCELLENT);
        add(data, "Book of the Dead Papyrus", "Ancient Egyptian", "Late Period", "Manuscript", Condition.POOR);
        add(data, "Ushabti Figure", "Ancient Egyptian", "Third Intermediate", "Funerary", Condition.FAIR);
        add(data, "Coptic Textile Fragment", "Coptic", "Byzantine Egypt", "Textile", Condition.CRITICAL);

        Artifact first = data.getArtifacts().get(0);
        first.getStories().addLast(new Story("Discovery",
                "Found in a royal tomb and moved to the museum after documentation."));
    }

    private static void add(MuseumData data, String name, String civ, String era, String cat, Condition c) {
        data.getArtifacts().addLast(new Artifact(data.nextArtifactId(), name, civ, era, cat, c));
    }
}
