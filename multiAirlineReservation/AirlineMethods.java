
import java.util.Scanner;

public class AirlineMethods{


//method for initializing all seats as available

public static void initializeSeats(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < anyArray.length; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < anyArray[arrayRowIndex].length; arrayColumnIndex++){

                        anyArray[arrayRowIndex][arrayColumnIndex] = 'O';

                }

        }

}


//method for displaying all available flights

public static void displayFlights(String[] anyFlightNumbers, String[] anyDestinations){

        System.out.println();

        System.out.println("Flights from Lagos");


        for(int flightIndex = 0; flightIndex < anyDestinations.length; flightIndex++){

                System.out.println((flightIndex + 1) + ". " + anyDestinations[flightIndex] + " " + anyFlightNumbers[flightIndex]);

        }

}


//method for displaying the seating arrangement of a selected flight

public static void displaySeats(char[][] anyArray){

        System.out.println();


        //displaying the seat numbers

        System.out.print("    ");

        for(int arrayColumnIndex = 0; arrayColumnIndex < anyArray[0].length; arrayColumnIndex++){

                System.out.print((arrayColumnIndex + 1) + " ");

        }

        System.out.println();


        //displaying the rows and their corresponding seats

        for(int arrayRowIndex = 0; arrayRowIndex < anyArray.length; arrayRowIndex++){

                System.out.print("Row " + (arrayRowIndex + 1) + " ");

                for(int arrayColumnIndex = 0; arrayColumnIndex < anyArray[arrayRowIndex].length; arrayColumnIndex++){

                        System.out.print(anyArray[arrayRowIndex][arrayColumnIndex] + " ");

                }

                System.out.println();

        }

}


//method for reserving a seat

public static void reserveSeat(char[][] anyArray, Scanner input){

        System.out.println();


        //collecting the row number from the user

        System.out.print("Enter row number: ");

        int userRowChoice = input.nextInt();


        //collecting the seat number from the user

        System.out.print("Enter seat number: ");

        int userSeatChoice = input.nextInt();


        //checking if the row number is valid

        if(userRowChoice < 1 || userRowChoice > anyArray.length){

                System.out.println("Invalid row number.");

                return;

        }


        //checking if the seat number is valid

        if(userSeatChoice < 1 || userSeatChoice > anyArray[userRowChoice - 1].length){

                System.out.println("Invalid seat number.");

                return;

        }


        //subtracting 1 because array indexes start from 0

        int selectedRowIndex = userRowChoice - 1;

        int selectedSeatIndex = userSeatChoice - 1;


        //checking if the selected seat is already reserved

        if(anyArray[selectedRowIndex][selectedSeatIndex] == 'X'){

                System.out.println("Sorry, this seat is already reserved.");

                return;

        }


        //updating the selected seat to reserved

        anyArray[selectedRowIndex][selectedSeatIndex] = 'X';


        System.out.println("Seat reserved successfully!");


}


}

