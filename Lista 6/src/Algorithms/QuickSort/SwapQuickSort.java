package Algorithms.QuickSort;

import Algorithms.QuickSort.Pivot.Pivot;
import core.AbstractSwappingSortingAlgorithm;

import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class SwapQuickSort<T> extends AbstractSwappingSortingAlgorithm<T> {

    private Pivot pivot;
    public SwapQuickSort(Comparator<? super T> comparator, Pivot pivot) {
        super(comparator);
        this.pivot = pivot;
    }

    @Override
    public List<T> sort(List<T> list) {
        quickSort(list, 0, list.size());
        return list;
    }

    private  void quickSort(List<T> list, int startIndex, int endIndex){
        if(endIndex - startIndex > 1){
            //int partition = pivot.partition(list, startIndex, endIndex);
            int partition = partition(list, startIndex, endIndex);
            quickSort(list, startIndex, partition);
            quickSort(list, partition+1, endIndex);
        }
    }

    public int partition(List<T> list, int startIndex, int endIndex) {
        int pivotIndex = pivot.choosePivot(startIndex, endIndex);
        swap(list, startIndex, pivotIndex);
        T pivotValue = list.get(startIndex);
        int biggerIndex = startIndex + 1;
        int lowerIndex = endIndex -1;

        do{
            while(biggerIndex <= lowerIndex && compare(list.get(biggerIndex), pivotValue) <= 0)
                biggerIndex++;
            while(compare(list.get(lowerIndex), pivotValue) > 0)
                lowerIndex--;
            if(biggerIndex < lowerIndex)
                swap(list, biggerIndex, lowerIndex);
        }while(biggerIndex < lowerIndex);

        swap(list, lowerIndex, startIndex);
        return lowerIndex;
    }
}
