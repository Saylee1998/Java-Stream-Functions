import java.util.Arrays;
import java.util.stream.IntStream;

public class ReverseInPlace {
    public static void revArrayInPlace(int[] arr){

        IntStream.range(0, arr.length/2).forEach(i->{
            int temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        });

        System.out.println(Arrays.toString(arr));
    }
    



    public static void main(String[] args) {
        int[] val = { 1, 4, 5, 7, 8 };
        revArrayInPlace(val);
    }
}
