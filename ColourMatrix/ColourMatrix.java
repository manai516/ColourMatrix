import java.util.Random;
import java.util.Scanner;

public class ColourMatrix {
    public static final int SIZE = 8;

    public static void main(String[] args) {
        int[][] colours = new int[SIZE][SIZE];
        int[][] rotatedColours = new int[SIZE][SIZE];
        int[][] doubleRotated = new int[SIZE][SIZE];
        int[][] tripleRotated = new int[SIZE][SIZE];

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
                tripleRotated[j][SIZE - 1 - i] = doubleRotated[i][j];
            }
        }

        System.out.println("Исходная матрица:");
        printMatrix(colours);
        System.out.println();

        if (turns == 1) {
            System.out.println("Поворот на 90°:");
            printMatrix(rotatedColours);
        } else if (turns == 2) {
            System.out.println("Поворот на 180°:");
            printMatrix(doubleRotated);
        } else if (turns == 3) {
            System.out.println("Поворот на 270°:");
            printMatrix(tripleRotated);
        } else {
            System.out.println("Неверный выбор. Доступны только 1, 2 или 3.");
        }

        input.close();
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}