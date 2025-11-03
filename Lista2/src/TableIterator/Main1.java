package TableIterator;

public class Main1 {

    public static void main(String[] args) {

        Integer[] array1 = new Integer[]{1, 2, 3, 4, 5, 6};
        Table<Integer> table1 = new Table<>(array1);
        printArray(array1);

        String[] array2 = new String[]{"e", "f", "g", "h"};
        Table<String> table2 = new Table<>(array2);
        printArray(array2);

        String[] array3 = new String[]{};
        Table<String> table3 = new Table<>(array3);
        printArray(array3);
    }

    public static<E> void printArray(E[] array){
        for(E i: array){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
