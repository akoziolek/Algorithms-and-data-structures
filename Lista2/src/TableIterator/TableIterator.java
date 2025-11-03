package TableIterator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class TableIterator<E> implements Iterator<E>{

    private E[] array;
    private int currentIndex = 0;
    private int arrayLength;

    public TableIterator(E[] array){
        this.array = array;
        if(array!=null){
            arrayLength=array.length;
        }
        else{
            arrayLength=0;
        }
    }

    @Override
    public boolean hasNext() {
        return currentIndex<arrayLength;
    }

    public E next() throws NoSuchElementException{
        if(hasNext()){
            return array[currentIndex++];
        }
        throw new NoSuchElementException();
    }

    public E[] getArray() {
        return array;
    }

    public void setArray(E[] array) {
        this.array = array;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public void setCurrentIndex(int currentIndex) {
        this.currentIndex = currentIndex;
    }

    public int getArrayLength() {
        return arrayLength;
    }

    public void setArrayLength(int arrayLength) {
        this.arrayLength = arrayLength;
    }
}
