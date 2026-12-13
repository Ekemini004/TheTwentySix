
public class SevenSegmentMethods{


//method for segment A

public static void segmentA(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 0){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment B

public static void segmentB(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 1 && arrayColumnIndex == 3){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment C

public static void segmentC(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 3 && arrayColumnIndex == 3){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment D

public static void segmentD(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 4){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment E

public static void segmentE(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 3 && arrayColumnIndex == 0){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment F

public static void segmentF(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 1 && arrayColumnIndex == 0){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for segment G

public static void segmentG(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        if(arrayRowIndex == 2){

                                anyArray[arrayRowIndex][arrayColumnIndex] = '#';

                        }

                }

        }

}


//method for displaying the complete seven segment array

public static void displayArray(char[][] anyArray){

        for(int arrayRowIndex = 0; arrayRowIndex < 5; arrayRowIndex++){

                for(int arrayColumnIndex = 0; arrayColumnIndex < 4; arrayColumnIndex++){

                        System.out.print(anyArray[arrayRowIndex][arrayColumnIndex]);

                }

                System.out.println();

        }

}


}

