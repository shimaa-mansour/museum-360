package museum;

import museum.service.MuseumData;
import museum.storage.FileStore;
import museum.storage.SampleData;
import museum.ui.MainFrame;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        MuseumData data = MuseumData.get();
        try {
            if (!FileStore.load(data)) {
                SampleData.seed(data);
            }
        } catch (UnsupportedOperationException e) {
            System.out.println("Not implemented yet: " + e.getMessage());
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
