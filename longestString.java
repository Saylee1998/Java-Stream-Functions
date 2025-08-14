// Given an array of strings, find the length of the longest string

import java.util.Arrays;

public class longestString {

    public static void lengthOfLongestString(String[] arr){
        int maxLength = Arrays.stream(arr).mapToInt(String::length).max().orElse(0);
        System.out.println(maxLength);
    }
    


    public static void main(String[] args) {
        String[] strings = {"Apple","Banana","Apricot","Avacado","Peach","Pomegranate"};
        lengthOfLongestString(strings);
        
    }
}
