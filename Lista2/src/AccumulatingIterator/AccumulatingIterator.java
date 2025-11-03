package AccumulatingIterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class AccumulatingIterator implements Iterator<Double> {

    private Iterator<Double> iterator;
    private double currentSum = 0;

    public AccumulatingIterator(Iterator<Double> iterator) throws Exception{
        if (iterator == null) {
            throw new Exception("Empty iterator");
        }
        else {
            this.iterator = iterator;
        }
    }

    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public Double next() throws NoSuchElementException {
        if(hasNext()){
            currentSum += iterator.next();
            return currentSum;
        }
        throw new NoSuchElementException();
    }
}
