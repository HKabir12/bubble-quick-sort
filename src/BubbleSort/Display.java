package BubbleSort;

public class Display {
    public void showSortedArray(int[] array) {
        System.out.println("Sorted Array:");
        for (int i : array) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
