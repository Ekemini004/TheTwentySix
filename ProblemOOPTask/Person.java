
import java.util.ArrayList;

public class Person {

    private String personName;

    private ArrayList<Problem> problems = new ArrayList<>();


    public Person(String personName) {

        this.personName = personName;

    }


    // Add a new problem to the person's list

    public void addProblem(Problem anyProblem) {

        problems.add(anyProblem);

    }


    // Solve a problem at a particular index

    public void solveProblem(int problemIndex) {

        if (problemIndex >= 0 && problemIndex < problems.size()) {

            problems.get(problemIndex).solve();

        }

    }


    // Display all problems that have not been solved

    public void reportUnsolvedProblems() {

        System.out.println("Unsolved problems for " + personName);


        for (int problemIndex = 0; problemIndex < problems.size(); problemIndex++) {

            Problem currentProblem = problems.get(problemIndex);


            if (!currentProblem.getIsSolved()) {

                System.out.println("Problem: " + currentProblem.getProblemName());

                System.out.println("Category: " + currentProblem.getProblemType());

                System.out.println();

            }

        }

    }



        
public void reportAllProblems(){

    System.out.println("\nAll problems for " + personName);


    for(int problemIndex = 0; problemIndex < problems.size(); problemIndex++){

            Problem currentProblem = problems.get(problemIndex);


            System.out.println("\nProblem Number: " + (problemIndex + 1));

            System.out.println("Problem: " + currentProblem.getProblemName());

            System.out.println("Category: " + currentProblem.getProblemType());


            if(currentProblem.getIsSolved()){

                    System.out.println("Status: Solved");

            }

            else{

                    System.out.println("Status: Unsolved");

            }

    }

}



}

