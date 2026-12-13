
import java.util.Scanner;

public class AirlineReservation{


public static void main(String [] args){

Scanner input = new Scanner(System.in);


//created an array to store the flight numbers

String [] flightNumbers = new String [3];

flightNumbers[0] = "SC101";
flightNumbers[1] = "SC202";
flightNumbers[2] = "SC303";


//created an array to store the destination names

String [] destinations = new String [3];

destinations[0] = "Abuja";
destinations[1] = "Port Harcourt";
destinations[2] = "Enugu";


//created a three dimensional array to store the seating arrangements of all flights
//each flight will have its own two dimensional array

char [][][] flightSeats = new char [3][][];


//created the individual seating arrangements for each flight

flightSeats[0] = new char [4][4];

flightSeats[1] = new char [5][4];

flightSeats[2] = new char [6][4];


//initializing all seats as available

for(int flightIndex = 0; flightIndex < flightSeats.length; flightIndex++){

        AirlineMethods.initializeSeats(flightSeats[flightIndex]);

}


//for collecting the users choice of destination

while(true){

        System.out.println();

        System.out.println("====================================");
        System.out.println("      AIRLINE RESERVATION SYSTEM");
        System.out.println("====================================");


        //displaying all available flights

        AirlineMethods.displayFlights(flightNumbers, destinations);


        System.out.print("Choose your destination (0 to exit): ");

        int flightChoice = input.nextInt();


        //checking if the user wants to exit the program

        if(flightChoice == 0){

                System.out.println("Thank you for using the airline reservation system!");

                break;

        }


        //checking if the users flight choice is valid

        if(flightChoice < 1 || flightChoice > destinations.length){

                System.out.println("Invalid destination selection. Please try again.");

                continue;

        }


        //subtracting 1 because array indexes start from 0

        int selectedFlightIndex = flightChoice - 1;


        //displaying the selected flight and destination

        System.out.println();

        System.out.println("Flight: " + flightNumbers[selectedFlightIndex]);

        System.out.println("Destination: " + destinations[selectedFlightIndex]);


        //displaying the seating arrangement belonging to the selected flight

        AirlineMethods.displaySeats(flightSeats[selectedFlightIndex]);


        //collecting the row and seat number and making a reservation

        AirlineMethods.reserveSeat(flightSeats[selectedFlightIndex], input);


        //displaying the updated seating arrangement

        System.out.println();

        System.out.println("Updated Seating Arrangement");

        AirlineMethods.displaySeats(flightSeats[selectedFlightIndex]);


}


}


}

