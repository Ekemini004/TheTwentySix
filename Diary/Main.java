
import java.util.Scanner;
import java.time.LocalDate;
import java.util.ArrayList;

public class Main{


    public static void main(String[] args){


        Scanner input = new Scanner(System.in);


        //creating a Diaries object to manage all the diaries

        Diaries myDiaries = new Diaries();


        int userChoice = 0;


        //this loop is responsible for keeping the main menu running until the user chooses to exit

        while(userChoice != 9){


                System.out.println("\n========== DIARY MANAGEMENT SYSTEM ==========");

                System.out.println("1. Create a diary");

                System.out.println("2. View all diaries");

                System.out.println("3. Add an entry to a diary");

                System.out.println("4. View diary entries");

                System.out.println("5. Find an entry by date");

                System.out.println("6. Delete an entry");

                System.out.println("7. Delete a diary");

                System.out.println("8. View a diary's details");

                System.out.println("9. Exit");


                //for collecting the user's menu choice

                System.out.print("\nEnter your choice: ");

                userChoice = input.nextInt();

                input.nextLine();


                //matching the user's choice to the operation they want to perform

                switch(userChoice){


                        case 1 -> {

                                //for collecting the name of the new diary

                                System.out.print("\nEnter diary name: ");

                                String diaryName = input.nextLine();


                                //checking whether a diary with this name already exists

                                Diary existingDiary = myDiaries.findDiaryByName(diaryName);


                                if(existingDiary == null){

                                        Diary newDiary = new Diary(diaryName);

                                        myDiaries.addDiary(newDiary);

                                        System.out.println("Diary created successfully.");

                                }

                                else{

                                        System.out.println("A diary with that name already exists.");

                                }

                        }


                        case 2 -> {

                                //for displaying all available diaries

                                ArrayList<Diary> allDiaries = myDiaries.getDiaries();


                                if(allDiaries.size() == 0){

                                        System.out.println("\nNo diaries have been created yet.");

                                }

                                else{

                                        System.out.println("\n========== YOUR DIARIES ==========");


                                        for(int diaryIndex = 0; diaryIndex < allDiaries.size(); diaryIndex++){

                                                System.out.println((diaryIndex + 1) + ". " + allDiaries.get(diaryIndex).getName());

                                        }

                                }

                        }


                        case 3 -> {

                                //for selecting the diary where the new entry will be added

                                System.out.print("\nEnter diary name: ");

                                String selectedDiaryName = input.nextLine();


                                Diary selectedDiary = myDiaries.findDiaryByName(selectedDiaryName);


                                if(selectedDiary != null){


                                        //for collecting the entry details

                                        System.out.print("Enter entry title: ");

                                        String entryTitle = input.nextLine();


                                        System.out.print("Enter entry content: ");

                                        String entryContent = input.nextLine();


                                        LocalDate entryDate = LocalDate.now();


                                        //creating a new diary entry

                                        DiaryEntry newEntry = new DiaryEntry(entryDate, entryTitle, entryContent);


                                        selectedDiary.addEntry(newEntry);


                                        System.out.println("Diary entry added successfully.");

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 4 -> {

                                //for displaying all entries belonging to a selected diary

                                System.out.print("\nEnter diary name: ");

                                String selectedDiaryName = input.nextLine();


                                Diary selectedDiary = myDiaries.findDiaryByName(selectedDiaryName);


                                if(selectedDiary != null){


                                        ArrayList<DiaryEntry> allEntries = selectedDiary.getEntries();


                                        if(allEntries.size() == 0){

                                                System.out.println("This diary has no entries yet.");

                                        }

                                        else{


                                                System.out.println("\n========== DIARY ENTRIES ==========");


                                                for(int entryIndex = 0; entryIndex < allEntries.size(); entryIndex++){

                                                        DiaryEntry currentEntry = allEntries.get(entryIndex);


                                                        System.out.println("\nEntry Number: " + (entryIndex + 1));

                                                        System.out.println("Date: " + currentEntry.getDate());

                                                        System.out.println("Title: " + currentEntry.getTitle());

                                                        System.out.println("Content: " + currentEntry.getContent());

                                                }

                                        }

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 5 -> {

                                //for finding a diary entry using its date

                                System.out.print("\nEnter diary name: ");

                                String selectedDiaryName = input.nextLine();


                                Diary selectedDiary = myDiaries.findDiaryByName(selectedDiaryName);


                                if(selectedDiary != null){


                                        System.out.print("Enter date (YYYY-MM-DD): ");

                                        String dateInput = input.nextLine();


                                        LocalDate searchDate = LocalDate.parse(dateInput);


                                        DiaryEntry matchingEntry = selectedDiary.findEntryByDate(searchDate);


                                        if(matchingEntry != null){

                                                System.out.println("\nEntry found!");

                                                System.out.println("Date: " + matchingEntry.getDate());

                                                System.out.println("Title: " + matchingEntry.getTitle());

                                                System.out.println("Content: " + matchingEntry.getContent());

                                        }

                                        else{

                                                System.out.println("No entry found for that date.");

                                        }

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 6 -> {

                                //for deleting an entry from a selected diary

                                System.out.print("\nEnter diary name: ");

                                String selectedDiaryName = input.nextLine();


                                Diary selectedDiary = myDiaries.findDiaryByName(selectedDiaryName);


                                if(selectedDiary != null){


                                        ArrayList<DiaryEntry> allEntries = selectedDiary.getEntries();


                                        if(allEntries.size() == 0){

                                                System.out.println("This diary has no entries to delete.");

                                        }

                                        else{


                                                //displaying entries so the user can select which one to delete

                                                for(int entryIndex = 0; entryIndex < allEntries.size(); entryIndex++){

                                                        DiaryEntry currentEntry = allEntries.get(entryIndex);


                                                        System.out.println((entryIndex + 1) + ". " + currentEntry.getTitle() + " (" + currentEntry.getDate() + ")");

                                                }


                                                System.out.print("\nEnter entry number to delete: ");

                                                int entryNumber = input.nextInt();

                                                input.nextLine();


                                                if(entryNumber >= 1 && entryNumber <= allEntries.size()){


                                                        DiaryEntry selectedEntry = allEntries.get(entryNumber - 1);


                                                        selectedDiary.removeEntry(selectedEntry);


                                                        System.out.println("Entry deleted successfully.");

                                                }

                                                else{

                                                        System.out.println("Invalid entry number.");

                                                }

                                        }

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 7 -> {

                                //for deleting an entire diary

                                System.out.print("\nEnter diary name to delete: ");

                                String diaryNameToDelete = input.nextLine();


                                Diary diaryToDelete = myDiaries.findDiaryByName(diaryNameToDelete);


                                if(diaryToDelete != null){

                                        myDiaries.removeDiary(diaryToDelete);

                                        System.out.println("Diary deleted successfully.");

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 8 -> {

                                //for displaying the details of a selected diary

                                System.out.print("\nEnter diary name: ");

                                String selectedDiaryName = input.nextLine();


                                Diary selectedDiary = myDiaries.findDiaryByName(selectedDiaryName);


                                if(selectedDiary != null){

                                        System.out.println("\nDiary Name: " + selectedDiary.getName());

                                        System.out.println("Number of Entries: " + selectedDiary.getEntries().size());

                                }

                                else{

                                        System.out.println("Diary not found.");

                                }

                        }


                        case 9 -> {

                                System.out.println("\nClosing Diary Management System. Goodbye!");

                        }


                        default -> {

                                System.out.println("\nInvalid choice. Please try again.");

                        }

                }


        }


    }


}

