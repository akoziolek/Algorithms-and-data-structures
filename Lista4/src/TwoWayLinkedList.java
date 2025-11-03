import java.util.Iterator;
import java.util.ListIterator;

public class TwoWayLinkedList<E> implements IList<E>{

    private class Element{

        private E value;
        private Element next;
        private Element prev;

        public E getValue() {
            return value;
        }

        public void setValue(E value) {
            this.value = value;
        }

        public void setNext(Element next) {
            this.next = next;
        }

        public Element getNext() {
            return next;
        }

        public Element getPrev() {
            return prev;
        }

        public void setPrev(Element prev) {
            this.prev = prev;
        }

        public String toString(){//toString?
            return  prev + " " + value + " " + next;
        }

        Element(E data){
            this.value=data;
        }
    }

    Element head;
    Element tail;

    //wersja gdzie glowa i ogon to sentinele
    //prawidlowa wersja
    //modyfikacja
    //insertbefore, insert after zeby bylo czytelniej
    public TwoWayLinkedList(){
        head = new Element(null);
        tail = new Element(null);
        head.setNext(tail);
        tail.setPrev(head);
    }

    private Element getElement(int index) throws IndexOutOfBoundsException{
        if(index < 0)
            throw new IndexOutOfBoundsException();
        Element currentElement = head.getNext();
        int count =0;
        while(!currentElement.equals(tail) && count<index){
            currentElement = currentElement.getNext();
            count++;
        }
        if(currentElement.equals(head) || currentElement.equals(tail))
            throw new IndexOutOfBoundsException();
        return currentElement;
    }

    private Element getElement(E value){
        Element currentElement = head.getNext();
        while(!currentElement.equals(tail)){
            if(!currentElement.getValue().equals(value))
                currentElement = currentElement.getNext();
            else
                return currentElement;
        }
        return null;
    }

    @Override
    public boolean add(E value) {
        Element element = new Element(value);
        element.setNext(tail);
        element.setPrev(tail.getPrev());
        tail.getPrev().setNext(element);
        tail.setPrev(element);
        return true;
    }

    @Override
    public void add(int index, E value) {
        Element prevElement = getElement(index);
        Element newElement = new Element(value);
        newElement.setPrev(prevElement.getPrev());
        newElement.setNext(prevElement.getNext());
        prevElement.getNext().setPrev(newElement);
        prevElement.getPrev().setNext(newElement);
    }

    @Override
    public void clear() {
        head.setNext(tail);
        tail.setPrev(head);
    }

    @Override
    public boolean contains(E value) {
        return indexOf(value) != -1;
    }

    @Override
    public E get(int index) throws IndexOutOfBoundsException{
        return getElement(index).getValue();
    }

    @Override
    public E set(int index, E value) {
        Element element = getElement(index);
        E prevValue = element.getValue();
        element.setValue(value);
        return prevValue;
    }

    @Override
    public int indexOf(E value) {
        Element currentElement = head.getNext();
        int index = 0;
        while (!currentElement.equals(tail)){
            if(currentElement.getValue().equals(value))
                return index;
            else {
                index++;
                currentElement = currentElement.getNext();
            }
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return head.getNext().equals(tail);
    }

    private void remove(Element element){
        element.getPrev().setNext(element.getNext());
        element.getNext().setPrev(element.getPrev());
    }
    @Override
    public E remove(int index) {
        Element element = getElement(index);
        remove(element);
        return element.getValue();
    }

    @Override
    public boolean remove(E value) {
        Element element = getElement(value);
        if(element != null) {
            remove(element);
            return true;
        }
        return false;
    }

    @Override
    public int size() {
        int size = 0;
        Element currentElement = head.getNext();
        while (!currentElement.equals(tail)){
            size++;
            currentElement = currentElement.getNext();
        }
        return size;
    }

//    public void rotateLeft(int n){
//        System.out.print("n: " + n);
//        int size = this.size();
//        if(size > 0) {
//            n = n % size;
//            if(n != 0) {
//                Element nthElement = getElement(n);
//                tail.setNext(head);
//                head.setPrev(tail);
//
//                if (!nthElement.equals(head))
//                    tail = nthElement.getPrev();
//                else
//                    tail = nthElement;
//
//                tail.setPrev(head);
//                head.setNext(nthElement);
//            }
//        }
//    }

    //pomijamy iteratory
    @Override
    public Iterator<E> iterator() {
        return null;
    }

    @Override
    public ListIterator<E> listIterator() {
        return null;
    }

    public void printList(){
        System.out.print("[ ");
        Element currentElement = head.getNext();
        while (!currentElement.equals(tail)){
            System.out.print(currentElement.getValue() + " ");
            currentElement = currentElement.getNext();
        }
        System.out.println("]");
    }
}
