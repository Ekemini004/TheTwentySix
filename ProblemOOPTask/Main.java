
import java.util.Scanner;

public class Main{


    public static void main(String[] args){


        Scanner input = new Scanner(System.in);


        //for collecting the person's name

        System.out.print("Enter person's name: ");

        String personName = input.nextLine();


        //creating a person object

        Person myPerson = new Person(personName);


        int userChoice = 0;


        //this loop is responsible for keeping the menu running until the user chooses to exit

        while(userChoice != 5){


                System.out.println("\n========== PERSONAL PROBLEM MANAGER ==========");

                System.out.println("1. Add a problem");

                System.out.println("2. View all problems");

                System.out.println("3. View unsolved problems");

                System.out.println("4. Solve a problem");

                System.out.println("5. Exit");


                //for collecting the user's menu choice

                System.out.print("\nEnter your choice: ");

                userChoice = input.nextInt();

                input.nextLine();


                //matching the user's choice to the operation they want to perform

                switch(userChoice){


                        case 1 -> {

                                //for collecting the problem's name

                                System.out.print("\nEnter problem name: ");

                                String problemName = input.nextLine();


                                //for displaying the available problem categories

                                System.out.println("\nChoose problem category:");

                                System.out.println("1. Financial");

                                System.out.println("2. Spiritual");

                                System.out.println("3. Education");

                                System.out.println("4. Business");

                                System.out.println("5. Technical");


                                //for collecting the user's category choice

                                System.out.print("Enter category choice: ");

                                int categoryChoice = input.nextInt();

                                input.nextLine();


                                ProblemType selectedProblemType = null;


                                //matching the user's choice to the correct problem type

                                switch(categoryChoice){


                                        case 1 -> selectedProblemType = ProblemType.FINANCIAL;

                                        case 2 -> selectedProblemType = ProblemType.SPIRITUAL;

                                        case 3 -> selectedProblemType = ProblemType.EDUCATION;

                                        case 4 -> selectedProblemType = ProblemType.BUSINESS;

                                        case 5 -> selectedProblemType = ProblemType.TECHNICAL;

                                        default -> System.out.println("Invalid category choice.");

                                }


                                //creating and adding the problem only when a valid category has been selected

                                if(selectedProblemType != null){


                                        Problem newProblem = new Problem(problemName, selectedProblemType);


                                        myPerson.addProblem(newProblem);


                                        System.out.println("Problem added successfully.");

                                }

                        }


                        case 2 -> {

                                //for displaying all the person's problems

                                myPerson.reportAllProblems();

                        }


                        case 3 -> {

                                //for displaying only problems that have not been solved

                                myPerson.reportUnsolvedProblems();

                        }


                        case 4 -> {

                                //for collecting the number of the problem the user wants to solve

                                System.out.print("\nEnter problem number you want to solve: ");

                                int problemNumber = input.nextInt();

                                input.nextLine();


                                //subtracting 1 because ArrayList indexes start from 0

                                int problemIndex = problemNumber - 1;


                                myPerson.solveProblem(problemIndex);

                        }


                        case 5 -> {

                                System.out.println("\nExiting problem manager. Goodbye!");

                        }


                        default -> {

                                System.out.println("\nInvalid choice. Please try again.");

                        }

                }


        }





    }


}

