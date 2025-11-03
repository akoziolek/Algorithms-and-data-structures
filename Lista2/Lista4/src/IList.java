import java.util.Iterator;
import java.util.ListIterator;

public interface IList<E> extends Iterable<E> {
    /**
     * adds value at the end of the list,
     * returns true if value was successfully added, false if not
     */
    boolean add(E value);
    /**
     * adds given value at given index,
     * throws {@linkplain  IndexOutOfBoundsException} when index is out of range,
     * returns true if value was successfully added, false if not
     */
    void add(int index, E value);
    /**clears the list of all values*/
    void clear();
    /**returns true if the list contains given value, false if not*/
    boolean contains(E value);
    /**
     * returns value from given index,
     * throws {@linkplain  IndexOutOfBoundsException} when index is out of range
     */
    E get(int index);
    /**
     * sets value at given index to given value,
     * returns value before change,
     * throws {@linkplain  IndexOutOfBoundsException} when index is out of range
     */
    E set(int index, E value);
    /**returns the index of given value in the list, -1 if it doesn't contain it*/
    int	indexOf(E value);
    /**returns true if the list is empty, false if not*/
    boolean	isEmpty();
    /**returns standard iterator for the list*/
    Iterator<E>	iterator();
    /**returns 2 way iterator for the list*/
    ListIterator<E>	listIterator();
    /**
     * removes the value from given index,
     * returns the removed value or null if it doesn't exist,
     * throws {@linkplain  IndexOutOfBoundsException} when index is out of range
     */
    E remove(int index);
    /**
     * removes given value,
     * returns true if value was found and removed, false if not
     */
    boolean	remove(E value);
    /**returns the number of elements in the list*/
    int size();
}

