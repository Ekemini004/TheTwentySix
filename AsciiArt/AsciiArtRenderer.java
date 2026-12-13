import java.util.Scanner;
public class AsciiArtRenderer {

    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
        System.out.println("Enter drawing character:");
        char userCharacter = input.next().charAt(0);
        
        char[][] array = new char[9][9];

        for (int row = 0; row < array.length; row++) {
            for (int column = 0; column < array[row].length; column++) {
                array[row][column] = ' ';
            }
        }

        array[0][4] = userCharacter;

        array[1][3] = userCharacter;
        array[1][4] = userCharacter;
        array[1][5] = userCharacter;

        array[2][2] = userCharacter;
        array[2][3] = userCharacter;
        array[2][4] = userCharacter;
        array[2][5] = userCharacter;
        array[2][6] = userCharacter;

        array[3][1] = userCharacter;
        array[3][2] = userCharacter;
        array[3][3] = userCharacter;
        array[3][4] = userCharacter;
        array[3][5] = userCharacter;
        array[3][6] = userCharacter;
        array[3][7] = userCharacter;

        array[4][0] = userCharacter;
        array[4][1] = userCharacter;
        array[4][2] = userCharacter;
        array[4][3] = userCharacter;
        array[4][4] = userCharacter;
        array[4][5] = userCharacter;
        array[4][6] = userCharacter;
        array[4][7] = userCharacter;
        array[4][8] = userCharacter;

        array[5][1] = userCharacter;
        array[5][2] = userCharacter;
        array[5][3] = userCharacter;
        array[5][4] = userCharacter;
        array[5][5] = userCharacter;
        array[5][6] = userCharacter;
        array[5][7] = userCharacter;

        array[6][2] = userCharacter;
        array[6][3] = userCharacter;
        array[6][4] = userCharacter;
        array[6][5] = userCharacter;
        array[6][6] = userCharacter;

        array[7][3] = userCharacter;
        array[7][4] = userCharacter;
        array[7][5] = userCharacter;

        array[8][4] = userCharacter;

        for (int row = 0; row < array.length; row++) {
            for (int column = 0; column < array[row].length; column++) {
                System.out.print(array[row][column]);
            }
            System.out.println();
        }
    }
}
