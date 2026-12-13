import java.util.Scanner;

public class AirLineReservation{


    public static void main(String [] args){

        Scanner input = new Scanner(System.in);

//created empty array and assigned values 1-9 to each position using a loop. omo e no easy!
//this is responsible for chooking the values into the arrayIndexes

        int placeHolder = 48; // 49 is the ascii value that represents the character--number 1
        char [][] arrayBasket = new char [6][4];



        for(int arrayRowIndex = 0; arrayRowIndex < arrayBasket.length; arrayRowIndex++){

            for(int arrayColumnIndex = 0; arrayColumnIndex < arrayBasket.length; arrayColumnIndex++){

                    arrayBasket[arrayRowIndex][arrayColumnIndex] = (char)placeHolder;


              }

         }





        int round = 24;
        while(round <= 24) {

            AirLineReservationMethods.displayArray(arrayBasket);
            //for the display of instruction/prompt to select a position 1-9
            System.out.print("Enter row number: ");
            int passangerRowNumber = input.nextInt();

            //matching the users choice of 1-9
            switch (passangerRowNumber) {

                case 1 -> {
                    System.out.print("Enter seat letter: ");
                    case 'A' ->  {
                        AllocateRowToSeat(passangerRowNumber, arrayBasket);
                        System.out.printf("Seat %d%s has been reserved. ", passangerRowNumber,'A');
                    }
                }
                    //stopped here!
                case 2 -> {
                    arrayBasket[0][1] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 3 -> {
                    arrayBasket[0][2] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 4 -> {
                    arrayBasket[1][0] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 5 -> {
                    arrayBasket[1][1] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 6 -> {
                    arrayBasket[1][2] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 7 -> {
                    arrayBasket[2][0] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 8 -> {
                    arrayBasket[2][1] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                case 9 -> {
                    arrayBasket[2][2] = 'X';
                    TicTacToeMethods.displayArray(arrayBasket);
                }

                default -> System.out.println("invalid number. Select a number from 1-9");

            }


            if (round == 5) break;

        }


    }