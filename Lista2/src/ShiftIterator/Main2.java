package ShiftIterator;
import TableIterator.Table;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {

        Integer[] array1 = new Integer[]{1, 2};
        Table<Integer> table1 = new Table<>(array1);
        ShiftIterator<Integer> iterator1 = new ShiftIterator<>(table1.iterator());
        printIteratorElements(iterator1);

        String[] array2 = new String[]{"e", "f", "g", "h"};
        Table<String> table2 = new Table<>(array2);
        ShiftIterator<String> iterator2 = new ShiftIterator<>(table2.iterator());
        printIteratorElements(iterator2);

        Integer[] array3 = new Integer[]{1};
        Table<Integer> table3 = new Table<>(array3);
        ShiftIterator<Integer> iterator3 = new ShiftIterator<>(table3.iterator());
        printIteratorElements(iterator3);

        Integer[] array4 = null;
        Table<Integer> table4 = new Table<>(array4);
        ShiftIterator<Integer> iterator4 = new ShiftIterator<>(table4.iterator());
        printIteratorElements(iterator4);


    }
    public static <E> void printIteratorElements(Iterator<E> iterator){
        while(iterator.hasNext()){
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }
}