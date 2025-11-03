package SortingAlgorithms;

import core.AbstractSwappingSortingAlgorithm;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class BinarySearchInsertSort<T> extends AbstractSwappingSortingAlgorithm<T> {
    // stabilny, O(logn)

    public BinarySearchInsertSort(Comparator<? super T> comparator) {
        super(comparator);
    }

    @Override
    public List<T> sort(List<T> list) {
        int size = list.size();
        int j;
        int insertionIndex;
        for(int i=1; i<size; i++){
            T value = list.get(i);
            j = i;
            insertionIndex = binarySearch(0, i-1,list, value);
            while(j > insertionIndex){
                swap(list, j, j-1);
                j--;
            }
            list.set(insertionIndex, value);
        }
        return list;
    }

    public int binarySearch(int startIndex, int endIndex, List<T> list, T value){
        int middleIndex;
        T middleValue;
        while(startIndex <= endIndex) {
            middleIndex = (startIndex + endIndex) / 2;
            middleValue = list.get(middleIndex);

            if(compare(middleValue, value) <= 0)
                startIndex = middleIndex + 1;
            else
                endIndex = middleIndex -1;
        }
        return startIndex;
    }
}
