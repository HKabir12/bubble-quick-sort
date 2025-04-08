package BubbleSort;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();
        inputFromUser input = new inputFromUser();
        bubbleSort sort = new bubbleSort();
        Display display = new Display();
        int[] array = input.getInput(size);
        sort.bubbleSort(array);
        display.showSortedArray(array);
    }
}
