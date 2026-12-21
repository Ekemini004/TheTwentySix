
import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries = new ArrayList<>();


    public void addDiary(Diary diary) {

        if (diary == null) {
            throw new InvalidDiaryException("Diary cannot be null");
        }

        diaries.add(diary);

    }


    public ArrayList<Diary> getDiaries() {
        return new ArrayList<>(diaries);
    }


    public Diary findDiaryByName(String name) {

        for (int diaryIndex = 0; diaryIndex < diaries.size(); diaryIndex++) {

            Diary currentDiary = diaries.get(diaryIndex);

            if (currentDiary.getName().equalsIgnoreCase(name)) {
                return currentDiary;
            }

        }

        return null;

    }


    public void removeDiary(Diary diary) {

        if (diary == null) {
            throw new InvalidDiaryException("Diary cannot be null");
        }

        diaries.remove(diary);

    }

}

import java.util.ArrayList;

public class Diaries {

    private ArrayList<Diary> diaries = new ArrayList<>();


    public void addDiary(Diary diary) {

        if (diary == null) {
            throw new InvalidDiaryException("Diary cannot be null");
        }

        diaries.add(diary);

    }


    public ArrayList<Diary> getDiaries() {
        return new ArrayList<>(diaries);
    }


    public Diary findDiaryByName(String name) {

        for (int diaryIndex = 0; diaryIndex < diaries.size(); diaryIndex++) {

            Diary currentDiary = diaries.get(diaryIndex);

            if (currentDiary.getName().equalsIgnoreCase(name)) {
                return currentDiary;
            }

        }

        return null;

    }


    public void removeDiary(Diary diary) {

        if (diary == null) {
            throw new InvalidDiaryException("Diary cannot be null");
        }

        diaries.remove(diary);

    }

}

