import java.util.Random;
import java.util.Scanner;

public class ColourMatrix {
    public static final int SIZE = 8;
    public static final char EMPTY = ' ';

    public static void main(String[] args) {
        int[][] colours = new int[SIZE][SIZE];
        int[][] rotatedColours = new int[SIZE][SIZE];
        int[][] doubleRotated = new int[SIZE][SIZE];
        int[][] rotatedDoubleRotated =  new int[SIZE][SIZE];

        Random random = new Random();
        Scanner input = new Scanner(System.in);

        System.out.println("Здравствуйте, на сколько нужен разворот? 1 - 90, 2 - 180, 3 - 270");

        int turns = input.nextInt();
        input.nextLine();

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colours[i][j] = random.nextInt(256);
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                rotatedColours[j][SIZE - 1 - i] = colours[i][j];
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                doubleRotated[j][SIZE - 1 - i] = rotatedColours[i][j];
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                rotatedDoubleRotated[j][SIZE - 1 - i] = doubleRotated[i][j];
            }
        }

        if (turns == 1) {
            printColours(colours);
            System.out.println();
            rotatedMatrix(rotatedColours);
        } else if (turns == 2) {
            printColours(colours);
            System.out.println();
            rotatedMatrix(doubleRotated);
        } else if (turns == 3) {
            printColours(colours);
            System.out.println();
            rotatedMatrix(rotatedDoubleRotated);
        } else {
            System.out.println("Неверный выбор, повторите еще раз! (Варианты выбора: 1, 2 или 3)");
        }
    }


    public static void printColours(int[][] colours) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", colours[i][j] + EMPTY);
            }
            System.out.println();
        }
    }

    public static void rotatedMatrix(int[][] rotatedColours) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", rotatedColours[i][j] + EMPTY);
            }
            System.out.println();
        }
    }
}