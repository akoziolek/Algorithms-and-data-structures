package Substrings;
public class Substrings {
    public static int[][] longestGrowingSubstrings(int[] numbers){
        if(numbers.length==0){
            return null;
        }

        int substringStart=0;
        int substringLength=1;
        int[][] growingSubstrings = new int[numbers.length][];
        int row=0;

        for(int i=0; i<numbers.length-1; i++){
            if(numbers[i]<numbers[i+1]) {
                substringLength++;
            }
            else{
                growingSubstrings[row] = new int[substringLength];
                System.arraycopy(numbers, substringStart, growingSubstrings[row],0, substringLength);
                substringStart=i+1;
                substringLength=1;
                row++;
            }
        }

        //ostatni ciag
        growingSubstrings[row] = new int[substringLength];
        System.arraycopy(numbers, substringStart, growingSubstrings[row], 0, substringLength);

        //pozbywanie sie pustego miejsca
        int[][] result = new int[row+1][];

        for(int i=0; i<row+1; i++){
                result[i] = new int[growingSubstrings[i].length];
                System.arraycopy(growingSubstrings[i], 0, result[i], 0, growingSubstrings[i].length);
        }

        return result;
    }

    public static int growingSubstringSpan(int[] numbers){
        if(numbers==null){
            return 0;
        }

        int currentLength = 1;
        int longestLength = 1;
        int smallestLength = numbers.length;

        for(int i=0; i<numbers.length-1; i++){
            if(numbers[i] < numbers[i+1]) {
                currentLength++;
            }
            else{
                smallestLength=Math.min(currentLength, smallestLength);
                longestLength=Math.max(currentLength, longestLength);
                currentLength=1;
            }
        }

        if(currentLength==numbers.length){
            smallestLength=currentLength;
            longestLength=currentLength;
        }
        else {
            smallestLength = Math.min(currentLength, smallestLength);
            longestLength = Math.max(currentLength, longestLength);
        }

        return longestLength-smallestLength;
    }
}
