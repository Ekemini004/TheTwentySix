
import java.time.LocalDate;
import java.util.ArrayList;

public class Diary {

    private String name;
    private ArrayList<DiaryEntry> entries = new ArrayList<>();


    public Diary(String name) {

        if (name == null || name.isBlank()) {
            throw new InvalidDiaryException("Diary name cannot be empty");
        }

        this.name = name;

    }


    public String getName() {
        return name;
    }


    public void addEntry(DiaryEntry entry) {

        if (entry == null) {
            throw new InvalidDiaryException("Diary entry cannot be null");
        }

        entries.add(entry);

    }


    public ArrayList<DiaryEntry> getEntries() {
        return new ArrayList<>(entries);
    }


    public DiaryEntry findEntryByDate(LocalDate date) {

        for (int entryIndex = 0; entryIndex < entries.size(); entryIndex++) {

            DiaryEntry currentEntry = entries.get(entryIndex);

            if (currentEntry.getDate().equals(date)) {
                return currentEntry;
            }

        }

        return null;

    }


    public void removeEntry(DiaryEntry entry) {

        if (entry == null) {
            throw new InvalidDiaryException("Diary entry cannot be null");
        }

        entries.remove(entry);

    }

}

