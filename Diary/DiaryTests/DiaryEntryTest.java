
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDate;


public class DiaryEntryTest{


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryDate_IsStored(){

        LocalDate entryDate = LocalDate.now();

        DiaryEntry myEntry = new DiaryEntry(entryDate, "My Day", "Today was a good day.");

        Assertions.assertEquals(entryDate, myEntry.getDate());

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryTitle_IsStored(){

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        Assertions.assertEquals("My Day", myEntry.getTitle());

    }


    @Test
    public void testThat_When_DiaryEntry_IsCreated_EntryContent_IsStored(){

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        Assertions.assertEquals("Today was a good day.", myEntry.getContent());

    }


}

