
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.time.LocalDate;


public class DiaryTest{


    @Test
    public void testThat_When_Diary_IsCreated_DiaryName_IsStored(){

        Diary myDiary = new Diary("Personal Diary");

        Assertions.assertEquals("Personal Diary", myDiary.getName());

    }


    @Test
    public void testThat_When_Entry_IsAdded_DiaryContainsTheEntry(){

        Diary myDiary = new Diary("Personal Diary");

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        myDiary.addEntry(myEntry);

        Assertions.assertEquals(1, myDiary.getEntries().size());

    }


    @Test
    public void testThat_When_Entry_IsAdded_DiaryCanFindEntryByDate(){

        Diary myDiary = new Diary("Personal Diary");

        LocalDate entryDate = LocalDate.now();

        DiaryEntry myEntry = new DiaryEntry(entryDate, "My Day", "Today was a good day.");

        myDiary.addEntry(myEntry);

        Assertions.assertEquals(myEntry, myDiary.findEntryByDate(entryDate));

    }


    @Test
    public void testThat_When_EntryIsNotFoundByDate_FindEntryByDate_ReturnsNull(){

        Diary myDiary = new Diary("Personal Diary");

        LocalDate searchDate = LocalDate.of(2026, 12, 13);

        Assertions.assertNull(myDiary.findEntryByDate(searchDate));

    }


    @Test
    public void testThat_When_Entry_IsRemoved_DiaryNoLongerContainsTheEntry(){

        Diary myDiary = new Diary("Personal Diary");

        DiaryEntry myEntry = new DiaryEntry(LocalDate.now(), "My Day", "Today was a good day.");

        myDiary.addEntry(myEntry);

        myDiary.removeEntry(myEntry);

        Assertions.assertEquals(0, myDiary.getEntries().size());

    }


}

