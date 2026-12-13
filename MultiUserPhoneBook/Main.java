
import java.util.ArrayList;
import java.util.Scanner;

public class Main
{

    public static void main(String[] args)
    {

        Scanner input = new Scanner(System.in);


        // create an ArrayList for storing all registered users

        ArrayList<User> users = new ArrayList<User>();


        // create the first user and add some contacts to their phonebook

        User firstUser = new User("ada", "ada123");

        firstUser.getContacts().add(new Contact("Mama", "08011112222", "mama@example.com"));
        firstUser.getContacts().add(new Contact("David", "08033334444", "david@example.com"));


        // create the second user and add some contacts to their phonebook

        User secondUser = new User("chidi", "chidi123");

        secondUser.getContacts().add(new Contact("Dad", "08055556666", "dad@example.com"));
        secondUser.getContacts().add(new Contact("Tunde", "08077778888", "tunde@example.com"));


        // add both users to the users ArrayList

        users.add(firstUser);
        users.add(secondUser);



        String welcomeMenu = """

                ==============================
                      MY PHONEBOOK
                ==============================

                1. Login
                0. Exit

                Enter your choice:
                """;


        String phonebookMenu = """

                ==============================
                      PHONEBOOK MENU
                ==============================

                1. View Contacts
                2. View Contact Details
                3. Logout
                0. Exit

                Enter your choice:
                """;


        boolean programRunning = true;


        // keep displaying the login menu until the user exits

        while(programRunning)
        {

            System.out.println(welcomeMenu);


            if(input.hasNextInt())
            {

                int menuChoice = input.nextInt();

                input.nextLine();


                switch(menuChoice)
                {

                    case 1:
                    {

                        // collect the user's login details

                        System.out.print("Enter username: ");
                        String enteredUsername = input.nextLine();

                        System.out.print("Enter password: ");
                        String enteredPassword = input.nextLine();


                        // check whether the login details are correct

                        User currentUser = PhonebookMethods.login(users, enteredUsername, enteredPassword);


                        if(currentUser == null)
                        {
                            System.out.println("\nInvalid username or password.");
                        }

                        else
                        {

                            System.out.println("\nWelcome, " + currentUser.getUsername() + "!");


                            boolean userLoggedIn = true;


                            // keep displaying the phonebook menu while this user is logged in

                            while(userLoggedIn)
                            {

                                System.out.println(phonebookMenu);


                                if(input.hasNextInt())
                                {

                                    int phonebookChoice = input.nextInt();

                                    input.nextLine();


                                    switch(phonebookChoice)
                                    {

                                        case 1:
                                        {

                                            PhonebookMethods.displayContacts(currentUser);

                                            break;
                                        }


                                        case 2:
                                        {

                                            PhonebookMethods.displayContactDetails(input, currentUser);

                                            break;
                                        }


                                        case 3:
                                        {

                                            System.out.println("You have successfully logged out.");

                                            userLoggedIn = false;

                                            break;
                                        }


                                        case 0:
                                        {

                                            System.out.println("Thank you for using My Phonebook.");

                                            userLoggedIn = false;
                                            programRunning = false;

                                            break;
                                        }


                                        default:
                                        {

                                            System.out.println("Invalid menu choice.");

                                        }

                                    }

                                }

                                else
                                {
                                    System.out.println("Please enter a valid number.");
                                    input.nextLine();
                                }

                            }

                        }

                        break;
                    }


                    case 0:
                    {

                        System.out.println("Thank you for using My Phonebook.");

                        programRunning = false;

                        break;
                    }


                    default:
                    {

                        System.out.println("Invalid menu choice.");

                    }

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

