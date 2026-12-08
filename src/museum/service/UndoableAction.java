package museum.service;

/**
 * Shared contract between all modules.
 * After any supported operation, record its inverse in the UndoManager, for example:
 *
 *   hall.place(artifact, r, c);
 *   data.getUndo().record(UndoableAction.of(
 *       "Placed " + artifact.getId() + " in " + hall.getId(),
 *       () -> hall.removeAt(r, c)));
 */
public interface UndoableAction {

    /** Text shown in the activity history. */
    String description();

    /** Reverses the operation. */
    void undo();

    static UndoableAction of(String description, Runnable undo) {
        return new UndoableAction() {
            @Override
            public String description() {
                return description;
            }

            @Override
            public void undo() {
                undo.run();
            }
        };
    }
}
