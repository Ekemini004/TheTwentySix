public class AirLineReservationMethods{


    public static void displayArray(char[][] anyArray){



        for( int arrayRowIndex = 0; arrayRowIndex < anyArray.length; arrayRowIndex++){

            for( int arrayColumnIndex = 0; arrayColumnIndex < anyArray.length; arrayColumnIndex++){


                System.out.print(anyArray[arrayRowIndex][arrayColumnIndex] + " ");


            }

            System.out.println();


        }

}


public static void AllocateRowToSeat(int passangerRow, char[][] seatArray){
    for(int columnCount = 0; columnCount <=4; columnCount++){
        seatArray[passangerRow][columnCount] = 'X';
    }
}







}