
import java.time.LocalDate;

public class DiaryEntry {

    private LocalDate date;
    private String title;
    private String content;


    public DiaryEntry(LocalDate date, String title, String content) {

        if (date == null) {
            throw new InvalidDiaryException("Entry date cannot be null");
        }

        if (title == null || title.isBlank()) {
            throw new InvalidDiaryException("Entry title cannot be empty");
        }

        if (content == null || content.isBlank()) {
            throw new InvalidDiaryException("Entry content cannot be empty");
        }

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

