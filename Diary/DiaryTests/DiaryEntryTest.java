
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.time.LocalDate;


public class DiaryEntryTest {


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryDate_IsStored() {

        LocalDate entryDate = LocalDate.now();

        DiaryEntry myEntry = new DiaryEntry(entryDate, "My Day", "Today was a good day.");

        Assertions.assertEquals(entryDate, myEntry.getDate());

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryTitle_IsStored() {

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        Assertions.assertEquals("My Day", myEntry.getTitle());

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryContent_IsStored() {

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        Assertions.assertEquals("Today was a good day.", myEntry.getContent());

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreatedWithNullDate_InvalidDiaryException_IsThrown() {

        Assertions.assertThrows(InvalidDiaryException.class,
                () -> new DiaryEntry(null, "My Day", "Today was a good day."));

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreatedWithEmptyTitle_InvalidDiaryException_IsThrown() {

        Assertions.assertThrows(InvalidDiaryException.class,
                () -> new DiaryEntry(LocalDate.now(), "", "Today was a good day."));

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreatedWithNullTitle_InvalidDiaryException_IsThrown() {

        Assertions.assertThrows(InvalidDiaryException.class,
                () -> new DiaryEntry(LocalDate.now(), null, "Today was a good day."));

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreatedWithEmptyContent_InvalidDiaryException_IsThrown() {

        Assertions.assertThrows(InvalidDiaryException.class,
                () -> new DiaryEntry(LocalDate.now(), "My Day", ""));

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreatedWithNullContent_InvalidDiaryException_IsThrown() {

        Assertions.assertThrows(InvalidDiaryException.class,
                () -> new DiaryEntry(LocalDate.now(), "My Day", null));

    }

}

