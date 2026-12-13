
import java.util.Scanner;

public class CinemaManagement{


public static void main(String [] args){

Scanner input = new Scanner(System.in);


//created an array to store the names of the movies

String [] movieNames = new String [3];

movieNames[0] = "The Lion Adventure";
movieNames[1] = "Space Explorers";
movieNames[2] = "Mystery at Midnight";


//created a three dimensional array to store the seating arrangements of all the movies
//each movie will have its own two dimensional array

char [][][] movieSeats = new char [3][][];


//created the individual seating arrangements for each movie

movieSeats[0] = new char [4][5];

movieSeats[1] = new char [5][6];

movieSeats[2] = new char [6][4];


//initializing all the seats as available

for(int movieIndex = 0; movieIndex < movieSeats.length; movieIndex++){

        CinemaMethods.initializeSeats(movieSeats[movieIndex]);

}


//for collecting the users choice of movie

while(true){

        System.out.println();

        System.out.println("================================");
        System.out.println("       CINEMA MANAGEMENT");
        System.out.println("================================");


        //displaying all available movies

        CinemaMethods.displayMovies(movieNames);


        System.out.print("Choose a movie (0 to exit): ");

        int movieChoice = input.nextInt();


        //checking if the user wants to exit the program

        if(movieChoice == 0){

                System.out.println("Thank you for using the cinema management system!");

                break;

        }


        //checking if the users movie choice is valid

        if(movieChoice < 1 || movieChoice > movieNames.length){

                System.out.println("Invalid movie selection. Please try again.");

                continue;

        }


        //subtracting 1 because array indexes start from 0

        int selectedMovieIndex = movieChoice - 1;


        //displaying the selected movie

        System.out.println();

        System.out.println("Movie: " + movieNames[selectedMovieIndex]);


        //displaying the seating arrangement belonging to the selected movie

        CinemaMethods.displaySeats(movieSeats[selectedMovieIndex]);


        //collecting the row and seat number and making a reservation

        CinemaMethods.reserveSeat(movieSeats[selectedMovieIndex], input);


        //displaying the updated seating arrangement

        System.out.println();

        System.out.println("Updated Seating Arrangement");

        CinemaMethods.displaySeats(movieSeats[selectedMovieIndex]);


}


}


}

