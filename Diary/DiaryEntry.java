import java.time.LocalDate;

public class DiaryEntry {

    private LocalDate date;
    private String title;
    private String content;

    public DiaryEntry(LocalDate date, String title, String content) {
        this.date = date;
        this.title = title;
        this.content = content;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}