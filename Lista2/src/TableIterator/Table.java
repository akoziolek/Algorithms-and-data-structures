package TableIterator;

import java.util.Iterator;

public class Table<E> implements Iterable<E>{

    private E[] array;

    public Table(E[] array){
        this.array=array;
    }

    public Iterator<E> iterator(){
        return new TableIterator<>(array);
    }

    public E[] getArray() {
        return array;
    }

    public void setArray(E[] array) {
        this.array = array;
    }
}
