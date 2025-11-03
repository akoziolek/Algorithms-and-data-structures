package ShiftIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class NthElementStartIterator<E> implements Iterator<E> {

    private Iterator<E> iterator;

    public NthElementStartIterator(Iterator<E> iterator, int iteratorStart){
        this.iterator=iterator;
        for(int i=0; i<iteratorStart; i++){
            iterator.next();
        }
    }

    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public E next() throws NoSuchElementException{
        if(hasNext()){
            return iterator.next();
        }
        throw new NoSuchElementException();
    }
}
