
import java.util.Scanner;

public class ContactMethods{


    //method for displaying all available contacts

    public static void displayContacts(
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts
    ){


            if(numberOfContacts == 0){

                    System.out.println("\nNo contacts available.");

            }

            else{


                    System.out.println("\n========== CONTACT LIST ==========");


                    for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                            System.out.println(
                                    (contactIndex + 1) + ". " + contactNames[contactIndex]
                            );

                    }

            }


    }



    //method for displaying the details of a selected contact

    public static void displayContactDetails(
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts,
            int selectedContactIndex
    ){


            if(selectedContactIndex >= 0 && selectedContactIndex < numberOfContacts){


                    System.out.println("\n------------------------------------");

                    System.out.println("CONTACT DETAILS");

                    System.out.println("------------------------------------");


                    System.out.println("Name: " + contactNames[selectedContactIndex]);

                    System.out.println("Phone: " + contactPhoneNumbers[selectedContactIndex]);

                    System.out.println("Email: " + contactEmailAddresses[selectedContactIndex]);


                    System.out.println("------------------------------------");

            }

            else{

                    System.out.println("Invalid contact number.");

            }


    }



    //method for checking whether a phone number already belongs to another contact

    public static boolean checkDuplicatePhoneNumber(
            String[] contactPhoneNumbers,
            int numberOfContacts,
            String phoneNumberToCheck
    ){


            for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                    if(contactPhoneNumbers[contactIndex].equals(phoneNumberToCheck)){

                            return true;

                    }

            }


            return false;


    }



    //method for searching for contacts using their names

    public static void searchContactByName(
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts,
            String searchName
    ){


            boolean contactFound = false;


            for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                    //checking whether the contact name contains the search text

                    if(contactNames[contactIndex].toLowerCase().contains(searchName.toLowerCase())){


                            System.out.println("\nContact found!");


                            displayContactDetails(
                                    contactNames,
                                    contactPhoneNumbers,
                                    contactEmailAddresses,
                                    numberOfContacts,
                                    contactIndex
                            );


                            contactFound = true;

                    }

            }


            if(!contactFound){

                    System.out.println("No matching contact found.");

            }


    }



    //method for searching for a contact using their phone number

    public static void searchContactByPhoneNumber(
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts,
            String searchPhoneNumber
    ){


            boolean contactFound = false;


            for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                    if(contactPhoneNumbers[contactIndex].equals(searchPhoneNumber)){


                            System.out.println("\nContact found!");


                            displayContactDetails(
                                    contactNames,
                                    contactPhoneNumbers,
                                    contactEmailAddresses,
                                    numberOfContacts,
                                    contactIndex
                            );


                            contactFound = true;

                    }

            }


            if(!contactFound){

                    System.out.println("No contact found with that phone number.");

            }


    }



    //method for editing the details of a selected contact

    public static void editContact(
            Scanner input,
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts,
            int selectedContactIndex
    ){


            if(selectedContactIndex >= 0 && selectedContactIndex < numberOfContacts){


                    //displaying the current details before making changes

                    displayContactDetails(
                            contactNames,
                            contactPhoneNumbers,
                            contactEmailAddresses,
                            numberOfContacts,
                            selectedContactIndex
                    );


                    System.out.println("\n========== EDIT CONTACT ==========");

                    System.out.println("1. Change name");

                    System.out.println("2. Change phone number");

                    System.out.println("3. Change email address");

                    System.out.println("4. Change all details");


                    System.out.print("\nChoose an option: ");

                    int editChoice = input.nextInt();

                    input.nextLine();


                    switch(editChoice){


                            case 1 -> {

                                    System.out.print("Enter new name: ");

                                    contactNames[selectedContactIndex] = input.nextLine();


                                    System.out.println("Contact name updated successfully.");

                            }


                            case 2 -> {

                                    System.out.print("Enter new phone number: ");

                                    String newPhoneNumber = input.nextLine();


                                    //checking for duplicate phone numbers, excluding the selected contact

                                    boolean phoneNumberExists = false;


                                    for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                                            if(contactIndex != selectedContactIndex &&
                                                    contactPhoneNumbers[contactIndex].equals(newPhoneNumber)){


                                                    phoneNumberExists = true;

                                            }

                                    }


                                    if(phoneNumberExists){

                                            System.out.println("This phone number already belongs to another contact.");

                                    }

                                    else{

                                            contactPhoneNumbers[selectedContactIndex] = newPhoneNumber;

                                            System.out.println("Phone number updated successfully.");

                                    }

                            }


                            case 3 -> {

                                    System.out.print("Enter new email address: ");

                                    contactEmailAddresses[selectedContactIndex] = input.nextLine();


                                    System.out.println("Email address updated successfully.");

                            }


                            case 4 -> {

                                    System.out.print("Enter new name: ");

                                    String newContactName = input.nextLine();


                                    System.out.print("Enter new phone number: ");

                                    String newContactPhone = input.nextLine();


                                    System.out.print("Enter new email address: ");

                                    String newContactEmail = input.nextLine();


                                    //checking whether the new phone number belongs to another contact

                                    boolean phoneNumberExists = false;


                                    for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                                            if(contactIndex != selectedContactIndex &&
                                                    contactPhoneNumbers[contactIndex].equals(newContactPhone)){


                                                    phoneNumberExists = true;

                                            }

                                    }


                                    if(phoneNumberExists){

                                            System.out.println("This phone number already belongs to another contact.");

                                    }

                                    else{


                                            contactNames[selectedContactIndex] = newContactName;

                                            contactPhoneNumbers[selectedContactIndex] = newContactPhone;

                                            contactEmailAddresses[selectedContactIndex] = newContactEmail;


                                            System.out.println("Contact details updated successfully.");

                                    }

                            }


                            default -> {

                                    System.out.println("Invalid edit choice.");

                            }

                    }

            }

            else{

                    System.out.println("Invalid contact number.");

            }


    }



    //method for deleting a contact from the arrays

    public static int deleteContact(
            Scanner input,
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts,
            int selectedContactIndex
    ){


            if(selectedContactIndex >= 0 && selectedContactIndex < numberOfContacts){


                    //displaying the contact details before deletion

                    displayContactDetails(
                            contactNames,
                            contactPhoneNumbers,
                            contactEmailAddresses,
                            numberOfContacts,
                            selectedContactIndex
                    );


                    System.out.print("\nAre you sure you want to delete this contact? (yes/no): ");

                    String deleteConfirmation = input.nextLine();


                    if(deleteConfirmation.equalsIgnoreCase("yes")){


                            //moving the remaining contacts one position backwards

                            for(int contactIndex = selectedContactIndex; contactIndex < numberOfContacts - 1; contactIndex++){


                                    contactNames[contactIndex] = contactNames[contactIndex + 1];

                                    contactPhoneNumbers[contactIndex] = contactPhoneNumbers[contactIndex + 1];

                                    contactEmailAddresses[contactIndex] = contactEmailAddresses[contactIndex + 1];

                            }


                            //clearing the last occupied position

                            contactNames[numberOfContacts - 1] = null;

                            contactPhoneNumbers[numberOfContacts - 1] = null;

                            contactEmailAddresses[numberOfContacts - 1] = null;


                            numberOfContacts--;


                            System.out.println("Contact deleted successfully.");

                    }

                    else{

                            System.out.println("Contact deletion cancelled.");

                    }

            }

            else{

                    System.out.println("Invalid contact number.");

            }


            return numberOfContacts;


    }



    //method for displaying statistics about the contact list

    public static void displayContactStatistics(
            String[] contactNames,
            String[] contactEmailAddresses,
            int numberOfContacts
    ){


            int contactsWithEmail = 0;

            int contactsWithoutEmail = 0;


            //counting contacts that have email addresses and those that do not

            for(int contactIndex = 0; contactIndex < numberOfContacts; contactIndex++){


                    if(contactEmailAddresses[contactIndex] != null &&
                            !contactEmailAddresses[contactIndex].isEmpty()){


                            contactsWithEmail++;

                    }

                    else{

                            contactsWithoutEmail++;

                    }

            }


            System.out.println("\n========== CONTACT STATISTICS ==========");

            System.out.println("Total contacts: " + numberOfContacts);

            System.out.println("Contacts with email addresses: " + contactsWithEmail);

            System.out.println("Contacts without email addresses: " + contactsWithoutEmail);


    }



    //method for sorting contacts alphabetically by name

    public static void sortContactsAlphabetically(
            String[] contactNames,
            String[] contactPhoneNumbers,
            String[] contactEmailAddresses,
            int numberOfContacts
    ){


            //using nested loops to compare contact names and arrange them alphabetically

            for(int firstContactIndex = 0; firstContactIndex < numberOfContacts - 1; firstContactIndex++){


                    for(int secondContactIndex = firstContactIndex + 1; secondContactIndex < numberOfContacts; secondContactIndex++){


                            if(contactNames[firstContactIndex].compareToIgnoreCase(contactNames[secondContactIndex]) > 0){


                                    //swapping the contact names

                                    String temporaryContactName = contactNames[firstContactIndex];

                                    contactNames[firstContactIndex] = contactNames[secondContactIndex];

                                    contactNames[secondContactIndex] = temporaryContactName;


                                    //swapping the phone numbers belonging to those contacts

                                    String temporaryPhoneNumber = contactPhoneNumbers[firstContactIndex];

                                    contactPhoneNumbers[firstContactIndex] = contactPhoneNumbers[secondContactIndex];

                                    contactPhoneNumbers[secondContactIndex] = temporaryPhoneNumber;


                                    //swapping the email addresses belonging to those contacts

                                    String temporaryEmailAddress = contactEmailAddresses[firstContactIndex];

                                    contactEmailAddresses[firstContactIndex] = contactEmailAddresses[secondContactIndex];

                                    contactEmailAddresses[secondContactIndex] = temporaryEmailAddress;

                            }

                    }

            }


    }


}

