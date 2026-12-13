
import java.util.Scanner;

public class ContactManagementSystem{


    public static void main(String[] args){


        Scanner input = new Scanner(System.in);


        //creating arrays to store the contact information

        String[] contactNames = new String[100];

        String[] contactPhoneNumbers = new String[100];

        String[] contactEmailAddresses = new String[100];


        //initializing the predefined contacts

        contactNames[0] = "Ada Okafor";
        contactPhoneNumbers[0] = "08031234567";
        contactEmailAddresses[0] = "ada@example.com";


        contactNames[1] = "Chidi Eze";
        contactPhoneNumbers[1] = "08059876543";
        contactEmailAddresses[1] = "chidi@example.com";


        contactNames[2] = "Amaka Bello";
        contactPhoneNumbers[2] = "08123456789";
        contactEmailAddresses[2] = "amaka@example.com";


        int numberOfContacts = 3;

        int userChoice = 0;


        //this loop is responsible for keeping the menu running until the user chooses to exit

        while(userChoice != 10){


                System.out.println("\n========== CONTACT MANAGEMENT ==========");

                System.out.println("1. Display all contacts");

                System.out.println("2. View contact details");

                System.out.println("3. Add a contact");

                System.out.println("4. Search by name");

                System.out.println("5. Search by phone number");

                System.out.println("6. Edit contact");

                System.out.println("7. Delete contact");

                System.out.println("8. Display contact statistics");

                System.out.println("9. Sort contacts alphabetically");

                System.out.println("10. Exit");


                //for collecting the user's menu choice

                System.out.print("\nEnter your choice: ");

                userChoice = input.nextInt();

                input.nextLine();


                //matching the user's choice to the operation they want to perform

                switch(userChoice){


                        case 1 -> {

                                //for displaying all available contacts

                                ContactMethods.displayContacts(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );

                        }


                        case 2 -> {

                                //for displaying the details of a selected contact

                                ContactMethods.displayContacts(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );


                                if(numberOfContacts > 0){

                                        System.out.print("\nEnter contact number to view: ");

                                        int contactNumber = input.nextInt();

                                        input.nextLine();


                                        int selectedContactIndex = contactNumber - 1;


                                        ContactMethods.displayContactDetails(
                                                contactNames,
                                                contactPhoneNumbers,
                                                contactEmailAddresses,
                                                numberOfContacts,
                                                selectedContactIndex
                                        );

                                }

                        }


                        case 3 -> {

                                //for collecting the information of a new contact

                                if(numberOfContacts < contactNames.length){


                                        System.out.print("\nEnter full name: ");

                                        String newContactName = input.nextLine();


                                        System.out.print("Enter phone number: ");

                                        String newContactPhone = input.nextLine();


                                        System.out.print("Enter email address: ");

                                        String newContactEmail = input.nextLine();


                                        //checking whether the phone number already belongs to another contact

                                        boolean phoneNumberExists = ContactMethods.checkDuplicatePhoneNumber(
                                                contactPhoneNumbers,
                                                numberOfContacts,
                                                newContactPhone
                                        );


                                        if(phoneNumberExists){

                                                System.out.println("A contact with this phone number already exists.");

                                        }

                                        else{


                                                //adding the new contact information at the next available position

                                                contactNames[numberOfContacts] = newContactName;

                                                contactPhoneNumbers[numberOfContacts] = newContactPhone;

                                                contactEmailAddresses[numberOfContacts] = newContactEmail;


                                                numberOfContacts++;


                                                System.out.println("Contact added successfully!");

                                        }

                                }

                                else{

                                        System.out.println("Contact list is full.");

                                }

                        }


                        case 4 -> {

                                //for searching for a contact using their name

                                System.out.print("\nEnter name to search: ");

                                String searchName = input.nextLine();


                                ContactMethods.searchContactByName(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts,
                                        searchName
                                );

                        }


                        case 5 -> {

                                //for searching for a contact using their phone number

                                System.out.print("\nEnter phone number to search: ");

                                String searchPhoneNumber = input.nextLine();


                                ContactMethods.searchContactByPhoneNumber(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts,
                                        searchPhoneNumber
                                );

                        }


                        case 6 -> {

                                //for displaying the contacts before selecting one to edit

                                ContactMethods.displayContacts(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );


                                if(numberOfContacts > 0){

                                        System.out.print("\nEnter contact number to edit: ");

                                        int contactNumber = input.nextInt();

                                        input.nextLine();


                                        int selectedContactIndex = contactNumber - 1;


                                        ContactMethods.editContact(
                                                input,
                                                contactNames,
                                                contactPhoneNumbers,
                                                contactEmailAddresses,
                                                numberOfContacts,
                                                selectedContactIndex
                                        );

                                }

                        }


                        case 7 -> {

                                //for displaying contacts before selecting one to delete

                                ContactMethods.displayContacts(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );


                                if(numberOfContacts > 0){

                                        System.out.print("\nEnter contact number to delete: ");

                                        int contactNumber = input.nextInt();

                                        input.nextLine();


                                        int selectedContactIndex = contactNumber - 1;


                                        numberOfContacts = ContactMethods.deleteContact(
                                                input,
                                                contactNames,
                                                contactPhoneNumbers,
                                                contactEmailAddresses,
                                                numberOfContacts,
                                                selectedContactIndex
                                        );

                                }

                        }


                        case 8 -> {

                                //for displaying statistics about the current contact list

                                ContactMethods.displayContactStatistics(
                                        contactNames,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );

                        }


                        case 9 -> {

                                //for arranging contacts alphabetically by name

                                ContactMethods.sortContactsAlphabetically(
                                        contactNames,
                                        contactPhoneNumbers,
                                        contactEmailAddresses,
                                        numberOfContacts
                                );

                                System.out.println("Contacts sorted alphabetically.");

                        }


                        case 10 -> {

                                System.out.println("\nExiting Contact Management System. Goodbye!");

                        }


                        default -> {

                                System.out.println("\nInvalid choice. Please try again.");

                        }

                }


        }


    }


}

