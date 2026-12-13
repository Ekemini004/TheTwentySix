
import java.util.ArrayList;
import java.util.Scanner;

public class PhonebookMethods
{


    // method for checking a user's login details

    public static User login(ArrayList<User> users, String enteredUsername, String enteredPassword)
    {

        for(int userIndex = 0; userIndex < users.size(); userIndex++)
        {

            if(users.get(userIndex).getUsername().equals(enteredUsername) &&
               users.get(userIndex).getPassword().equals(enteredPassword))
            {
                return users.get(userIndex);
            }

        }

        return null;
    }



    // method for displaying all contacts belonging to the current user

    public static void displayContacts(User currentUser)
    {

        ArrayList<Contact> userContacts = currentUser.getContacts();


        if(userContacts.isEmpty())
        {
            System.out.println("You currently have no contacts.");
        }

        else
        {

            for(int contactIndex = 0; contactIndex < userContacts.size(); contactIndex++)
            {

                System.out.println((contactIndex + 1) + ". " + userContacts.get(contactIndex).getName());

            }

        }

    }



    // method for displaying the details of a selected contact

    public static void displayContactDetails(Scanner input, User currentUser)
    {

        ArrayList<Contact> userContacts = currentUser.getContacts();


        if(userContacts.isEmpty())
        {
            System.out.println("You currently have no contacts.");
        }

        else
        {

            // display all available contacts first

            displayContacts(currentUser);


            System.out.print("\nEnter the contact number you want to view: ");


            if(input.hasNextInt())
            {

                int selectedContactNumber = input.nextInt();

                input.nextLine();


                if(selectedContactNumber >= 1 && selectedContactNumber <= userContacts.size())
                {

                    Contact selectedContact = userContacts.get(selectedContactNumber - 1);


                    String contactDetails = """

                            ===== CONTACT DETAILS =====

                            Name: %s
                            Phone Number: %s
                            Email Address: %s

                            """.formatted(
                                    selectedContact.getName(),
                                    selectedContact.getPhoneNumber(),
                                    selectedContact.getEmailAddress()
                            );

                    System.out.println(contactDetails);

                }

                else
                {
                    System.out.println("Invalid contact number.");
                }

            }

            else
            {
                System.out.println("Please enter a valid number.");
                input.nextLine();
            }

        }

    }

}

