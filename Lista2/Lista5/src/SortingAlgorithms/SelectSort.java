package SortingAlgorithms;

import core.AbstractSwappingSortingAlgorithm;

import java.util.Comparator;
import java.util.List;

public class SelectSort<T> extends AbstractSwappingSortingAlgorithm<T> {
    //niestabilny
    public SelectSort(Comparator<? super T> comparator) {
        super(comparator);
    }

    @Override
    public List<T> sort(List<T> list){
        int size = list.size();
        int minIndex;
        int maxIndex;

        for(int slot=0; slot < size/2; slot++){
            minIndex = slot;
            maxIndex = size -1 - slot;
            for(int check = slot; check < size - slot; check++){
                if(compare(list.get(check), list.get(minIndex)) < 0)
                    minIndex = check;
                else if(compare(list.get(check), list.get(maxIndex)) > 0)
                    maxIndex = check;
            }
            if(minIndex != slot)
                swap(list, minIndex, slot);
            if(maxIndex == slot)
                maxIndex = minIndex;
            swap(list, maxIndex, size -1 - slot);
        }
        return list;
    }
}
