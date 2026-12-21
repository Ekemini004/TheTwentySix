
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class DiariesTest {


    @Test
    public void testThat_When_Diary_IsAdded_DiariesContainsTheDiary() {

        Diaries myDiaries = new Diaries();

        Diary myDiary = new Diary("Personal Diary");

        myDiaries.addDiary(myDiary);

        Assertions.assertEquals(1, myDiaries.getDiaries().size());

    }


    @Test
    public void testThat_When_NullDiary_IsAdded_InvalidDiaryException_IsThrown() {

        Diaries myDiaries = new Diaries();

        Assertions.assertThrows(InvalidDiaryException.class, () -> myDiaries.addDiary(null));

        Assertions.assertEquals(0, myDiaries.getDiaries().size());

    }


    @Test
    public void testThat_When_Diary_IsSearchedByName_DiariesReturnsTheCorrectDiary() {

        Diaries myDiaries = new Diaries();

        Diary myDiary = new Diary("Personal Diary");

        myDiaries.addDiary(myDiary);

        Assertions.assertEquals(myDiary, myDiaries.findDiaryByName("Personal Diary"));

    }


    @Test
    public void testThat_When_DiaryName_IsSearchedWithoutMatchingAnyDiary_FindDiaryByName_ReturnsNull() {

        Diaries myDiaries = new Diaries();

        Assertions.assertNull(myDiaries.findDiaryByName("School Diary"));

    }


    @Test
    public void testThat_When_Diary_IsRemoved_DiariesNoLongerContainsTheDiary() {

        Diaries myDiaries = new Diaries();

        Diary myDiary = new Diary("Personal Diary");

        myDiaries.addDiary(myDiary);

        myDiaries.removeDiary(myDiary);

        Assertions.assertEquals(0, myDiaries.getDiaries().size());

    }


    @Test
    public void testThat_When_NullDiary_IsRemoved_InvalidDiaryException_IsThrown() {

        Diaries myDiaries = new Diaries();

        Assertions.assertThrows(InvalidDiaryException.class, () -> myDiaries.removeDiary(null));

        Assertions.assertEquals(0, myDiaries.getDiaries().size());

    }


}

