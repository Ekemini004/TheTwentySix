
import java.util.Scanner;

public class SevenSegmentConverter{


public static void main(String [] args){

Scanner input = new Scanner(System.in);


//created empty array with 5 rows and 4 columns
//fill it with zeros first so that we can see the actual array.

char [][] displayArray = new char [5][4];


for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

        for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                displayArray[arrayRowIndex][arrayColumnIndex] = '0';

                System.out.print(displayArray[arrayRowIndex][arrayColumnIndex] + " ");

        }

        System.out.println();

}


//for collecting the users binary input

while(true){

        System.out.print("Enter an 8-bit binary value: ");
        String userInput = input.nextLine();


        //reset the array to empty spaces before processing another input

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        displayArray[arrayRowIndex][arrayColumnIndex] = ' ';

                }

        }


        //matching the users input to the appropriate segment

        //index 1 represents G

        if(userInput.charAt(1) == '1'){

                SevenSegmentMethods.segmentG(displayArray);

        }


        //index 2 represents F

        if(userInput.charAt(2) == '1'){

                SevenSegmentMethods.segmentF(displayArray);

        }


        //index 3 represents E

        if(userInput.charAt(3) == '1'){

                SevenSegmentMethods.segmentE(displayArray);

        }


        //index 4 represents D

        if(userInput.charAt(4) == '1'){

                SevenSegmentMethods.segmentD(displayArray);

        }


        //index 5 represents C

        if(userInput.charAt(5) == '1'){

                SevenSegmentMethods.segmentC(displayArray);

        }


        //index 6 represents B

        if(userInput.charAt(6) == '1'){

                SevenSegmentMethods.segmentB(displayArray);

        }


        //index 7 represents A

        if(userInput.charAt(7) == '1'){

                SevenSegmentMethods.segmentA(displayArray);

        }


        //for displaying the complete seven segment array

        SevenSegmentMethods.displayArray(displayArray);


}


}


}

