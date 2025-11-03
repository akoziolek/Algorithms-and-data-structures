package SortingAlgorithms;

import core.AbstractSwappingSortingAlgorithm;

import java.util.Comparator;
import java.util.List;

public class ShakerSort<T> extends AbstractSwappingSortingAlgorithm<T> {
    //stabilny
    public ShakerSort(Comparator<? super T> comparator) {
        super(comparator);
    }

    @Override
    public List<T> sort(List<T> list) {
        boolean wasSwapped = true;
        int right = list.size() -1;
        int left = 0;
        while (wasSwapped) {
            wasSwapped = false;
            for (int i = left; i < right; i++) {
                if (compare(list.get(i), list.get(i + 1)) > 0) {
                    swap(list, i, i + 1);
                    wasSwapped = true;
                }
            }

            if(!wasSwapped) break;
            wasSwapped = false;
            right--;

            for (int i = right; i > left; i--) {
                if (compare(list.get(i - 1), list.get(i)) > 0) {
                    swap(list, i - 1, i);
                    wasSwapped = true;
                }
            }
            left++;

        }

        return list;
    }
}
