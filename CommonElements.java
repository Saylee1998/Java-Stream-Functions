// to find common elements from given two arrays

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.*;

public class CommonElements {

    public static void fetchCommonElements(int[] arr1, int[] arr2) {
        List<Integer> commonelements = Arrays.stream(arr1)
                .filter(number -> Arrays.stream(arr2).anyMatch(arr2Number -> arr2Number == number)).boxed()
                .collect(Collectors.toList());
        System.out.println(commonelements);

    }

    public static void main(String[] args) {
        int[] val1 = { 1, 4, 5, 7, 8 };
        int[] val2 = { 4, 6, 8, 9, 3 };

        fetchCommonElements(val1, val2);
    }

}
