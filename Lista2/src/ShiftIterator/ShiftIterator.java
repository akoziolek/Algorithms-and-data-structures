package ShiftIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class ShiftIterator<E> implements Iterator<E> {

    private NthElementStartIterator<E> nthNumberIterator;
    private List<E> copiedData = new ArrayList<>();
    private int iteratorStart = -1;

    public ShiftIterator(Iterator<E> iterator){
        if(iterator != null) {
            copyData(iterator);
            nthNumberIterator = new NthElementStartIterator<E>(copiedData.iterator(), iteratorStart);
            iteratorStart = 0;
        }
    }

    @Override
    public boolean hasNext() {
        if(nthNumberIterator.hasNext()){
            return true;
        }
        else if(iteratorStart < copiedData.size()) {
                iteratorStart++;
                nthNumberIterator = new NthElementStartIterator<E>(copiedData.iterator(), iteratorStart);
                System.out.println();
                return nthNumberIterator.hasNext();
        }
        return false;
    }

    @Override
    public E next() throws NoSuchElementException{
        if(hasNext()){
            return nthNumberIterator.next();
        }
        throw new NoSuchElementException();
    }

    public void copyData(Iterator<E> iterator){
        while(iterator.hasNext()){
            copiedData.add(iterator.next());
        }
    }
}




