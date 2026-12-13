import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries = new ArrayList<>();

    public void addDiary(Diary diary) {
        diaries.add(diary);
    }

    public ArrayList<Diary> getDiaries() {
        return new ArrayList<>(diaries);
    }

    public Diary findDiaryByName(String name) {

        for (Diary diary : diaries) {
            if (diary.getName().equalsIgnoreCase(name)) {
                return diary;
            }
        }

        return null;
    }

    public void removeDiary(Diary diary) {
        diaries.remove(diary);
    }
}