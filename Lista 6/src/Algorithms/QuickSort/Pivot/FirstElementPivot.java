package Algorithms.QuickSort.Pivot;

import java.util.List;

public class FirstElementPivot extends Pivot{
    @Override
    public int choosePivot(int startIndex, int endIndex) {
        return startIndex;
    }
}
