package dsa.arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3, 4, 5, 5, 6, 7, 9};
        int newLength = removeDuplicates(arr);

        System.out.println("Array with unique elements:");
        for (int i = 0; i < newLength; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nNew length: " + newLength);
    }

    /**
     * Removes duplicates from a sorted array in-place by modifying it.
     * The unique elements will be at the beginning of the array.
     *
     * @param arr The sorted integer array. Assumed to be sorted in non-decreasing order.
     * @return The new length of the array containing only unique elements.
     */
    private static int removeDuplicates(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int pointer = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[pointer] < arr[i]) {
                pointer++;
                arr[pointer] = arr[i];
            }
        }
        return pointer + 1;
    }
}
