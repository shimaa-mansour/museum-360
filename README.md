# MUSEUM 360 – Smart Museum Management System

CSC313 Data Structures project — Java + Swing (desktop). All data structures are implemented manually in `src/museum/ds` (no `java.util` collections).

## Run
Open the project folder in IntelliJ IDEA → right-click `src` → **Mark Directory as → Sources Root** → run `museum.Main`.

## Structure
```
src/museum/
  ds/        SinglyLinkedList, ArrayStack, LinkedQueue, CircularQueue
  model/     Artifact, Story, Hall (2D array), StorageRoom (1D array), Visitor, RestorationRequest, Activity
  service/   MuseumData (shared state), UndoManager, UndoableAction
  storage/   FileStore (save/load in data/), SampleData
  ui/        MainFrame (sidebar), Theme, one page per module
```

## Data structures
| Structure | Used for |
|---|---|
| Singly Linked List | artifacts list, stories of each artifact (Time Capsule), activity log |
| 2D Array | positions inside each exhibition hall (prevents two artifacts in one place) |
| 1D Array | halls list, storage rooms, shelves inside a storage room |
| Circular Queue | visitor entrance queue (fixed waiting capacity) |
| Queue (linked) | restoration requests, processed in order of arrival |
| Stack | Undo of the last supported operation |

## Team split
| | Menna | Shaimaa |
|---|---|---|
| Data structures | SinglyLinkedList, ArrayStack | LinkedQueue, CircularQueue, Hall, StorageRoom |
| Pages | Artifacts, Time Capsule, Activity History | Halls & Exhibitions, Storage, Visitors, Restoration |
| Other | FileStore, UndoManager | |
| Together | Dashboard, testing, documentation | |

Rule: each person edits only her own files. If a shared file (`MuseumData`, models) must change, tell the other first.
