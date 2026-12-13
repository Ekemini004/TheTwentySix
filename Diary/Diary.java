import java.time.LocalDate;
import java.util.ArrayList;

public class Diary {

    private String name;
    private ArrayList<DiaryEntry> entries = new ArrayList<>();

    public Diary(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addEntry(DiaryEntry entry) {
        entries.add(entry);
    }

    public ArrayList<DiaryEntry> getEntries() {
        return new ArrayList<>(entries);
    }

    public DiaryEntry findEntryByDate(LocalDate date) {

        for (DiaryEntry entry : entries) {
            if (entry.getDate().equals(date)) {
                return entry;
            }
        }

        return null;
    }

    public void removeEntry(DiaryEntry entry) {
        entries.remove(entry);
    }
}