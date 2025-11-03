package Substrings;

import java.util.Arrays;

public class Main3 {
    public static void printArray(int[][] numbers){
        if(numbers!=null) {
            for (int i = 0; i < numbers.length; i++) {
                System.out.println(Arrays.toString(numbers[i]));
            }
        }
    }

    public static void main(String[] args) {

        int[] array1 = new int[]{1,4,2,4,68,3,9,4,3,8,9,11,12};
        System.out.println(Arrays.toString(array1));
        printArray(Substrings.longestGrowingSubstrings(array1));
        System.out.println(Substrings.growingSubstringSpan(array1) +"\n");

        int[] array2 =new int[]{1};
        System.out.println(Arrays.toString(array2));
        printArray(Substrings.longestGrowingSubstrings(array2));
        System.out.println(Substrings.growingSubstringSpan(array2) +"\n");

        int[] array3 =new int[]{7,8,9};
        System.out.println(Arrays.toString(array3));
        printArray(Substrings.longestGrowingSubstrings(array3));
        System.out.println(Substrings.growingSubstringSpan(array3) +"\n");

        int[] array4 =new int[]{89,99,56,103,45,-6,-3,54};
        System.out.println(Arrays.toString(array4));
        printArray(Substrings.longestGrowingSubstrings(array4));
        System.out.println(Substrings.growingSubstringSpan(array4) +"\n");

        int[] array5 =new int[]{1};
        System.out.println(Arrays.toString(array5));
        printArray(Substrings.longestGrowingSubstrings(array5));
        System.out.println(Substrings.growingSubstringSpan(array5) +"\n");

        int[] array6 =new int[]{9,8,7,6,5,4,3,2,1};
        System.out.println(Arrays.toString(array6));
        printArray(Substrings.longestGrowingSubstrings(array6));
        System.out.println(Substrings.growingSubstringSpan(array6) +"\n");

        int[] array7 =new int[]{};
        System.out.println(Arrays.toString(array7));
        printArray(Substrings.longestGrowingSubstrings(array7));
        System.out.println(Substrings.growingSubstringSpan(array7) +"\n");
    }
}