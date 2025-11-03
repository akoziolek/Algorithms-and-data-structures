package AccumulatingIterator;

import TableIterator.TableIterator;

import java.util.ArrayList;
import java.util.Arrays;

public class Main3 {

    public static void main(String[] args){

        Double[] array1 = new Double[]{1.0, 2.0, 3.0, 4.0, 5.0};
        testAccumulatingIterator(array1);

        ArrayList<Double> arrayList2 = new ArrayList<>(Arrays.asList());
        testAccumulatingIterator(arrayList2);

        ArrayList<Double> arrayList3 = new ArrayList<>(Arrays.asList(-2.0, 5.0, 4.0, 7.0, 9.0));
        testAccumulatingIterator(arrayList3);

        ArrayList<Double> arrayList4 = new ArrayList<>(Arrays.asList(-8.2, -5.0, 4.6, 7.1, 9.0));
        testAccumulatingIterator(arrayList4);

    }

    public static void printSums(AccumulatingIterator iterator){
        while(iterator.hasNext()){
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    public static void testAccumulatingIterator(Double[] array){
        try {
            AccumulatingIterator iterator = new AccumulatingIterator(new TableIterator<>(array));
            printSums(iterator);
        }catch(Exception e){

        }
    }

    public static void testAccumulatingIterator(ArrayList<Double> array){
        try {
            AccumulatingIterator iterator = new AccumulatingIterator(array.iterator());
            printSums(iterator);
        }catch(Exception e){
        }
    }
}
