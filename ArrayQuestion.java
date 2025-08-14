
//to find second smallest element in an array

import java.util.Arrays;

public class ArrayQuestion {

    public static void fetchSecondSmallest(int[] arr) {
        int secondSmallestNum = Arrays.stream(arr).distinct().sorted().skip(1).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not present"));
        System.out.println(secondSmallestNum);
    }

    public static void main(String[] args) {
        int[] numbers = { 1, 2, 1, 4, 7, 9 };
        fetchSecondSmallest(numbers);
    }
}
