package Algorithms.QuickSort.Pivot;

import java.util.List;
import java.util.Random;

public class RandomElementPivot extends Pivot {

    private Random random = new Random();

    @Override
    public int choosePivot(int startIndex, int endIndex) {
        return random.nextInt(startIndex, endIndex);
    }
}