package BubbleSort;

import java.util.Scanner;

public class inputFromUser {

    public int[] getInput(int size) {
        Scanner scanner = new Scanner(System.in);
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }
}
