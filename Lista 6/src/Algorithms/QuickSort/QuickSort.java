package Algorithms.QuickSort;
import Algorithms.QuickSort.Pivot.*;
import core.AbstractSwappingSortingAlgorithm;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class QuickSort<T>  extends AbstractSwappingSortingAlgorithm<T>{

    /*Implementując sortowanie szybkie, metodę wyboru pivota warto
przekazywać do konstruktora w postaci obiektu z metodą.
     */

    private Pivot pivot;
    public QuickSort(Comparator<? super T> comparator, Pivot pivot) {
        super(comparator);
        this.pivot = pivot;
    }

    @Override
    public List<T> sort(List<T> list) {
        int size = list.size();
        if (size <= 1)
            return list;

        int pivotIndex = pivot.choosePivot(0, list.size());
        T value = list.get(pivotIndex);
        List<T> equal = new LinkedList<>();
        List<T> bigger = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            T current = list.removeFirst();
            int compResult = compare(current, value);
            if (compResult == 0) {
                equal.addLast(current);
            }
            else if (compResult < 0)
                list.addLast(current);
            else
                bigger.addLast(current);
        }

        list = sort(list);
        bigger = sort(bigger);
        list.addAll(equal);
        list.addAll(bigger);
        return list;
    }

}
