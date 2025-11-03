import java.util.Iterator;
import java.util.ListIterator;

public class TwoWayLinkedList2<E> implements IList<E>{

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

    Element head = null;
    Element tail = null;
    Element sentinelStart;
    Element sentinelEnd;

    //wersja gdzie glowa i ogon to pierszwy i ostatni element, a sentinele sa na poczatku i koncu tablicy
    public TwoWayLinkedList2(){
        sentinelStart = new Element(null);
        sentinelEnd = new Element(null);
        sentinelStart.setNext(sentinelEnd);
        sentinelEnd.setPrev(sentinelStart);
    }

    private Element getElement(int index) throws IndexOutOfBoundsException{
        if(index < 0)
            throw new IndexOutOfBoundsException();
        Element currentElement = sentinelStart.getNext();
        int count =0;
        while(!currentElement.equals(sentinelEnd) && count<index){
            currentElement = currentElement.getNext();
            count++;
        }
        if(currentElement.equals(sentinelEnd))
            throw new IndexOutOfBoundsException();
        return currentElement;
    }

    private Element getElement(E value){
        Element currentElement = sentinelStart.getNext();
        while(!currentElement.equals(sentinelEnd)){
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
        if(head == null){
            head = element;
        }
        tail = element;
        element.setPrev(sentinelEnd.getPrev());
        element.setNext(sentinelEnd);
        sentinelEnd.getPrev().setNext(element);
        sentinelEnd.setPrev(element);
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
        changeHeadOrTailIfNeeded(prevElement, newElement);
    }

    private void changeHeadOrTailIfNeeded(Element prevElement, Element newElement){
        if(prevElement.equals(head) && prevElement.equals(tail)){
            head = newElement;
            tail = newElement;
        }
        else if(prevElement.equals(head)){
            head = newElement;
        } else if (prevElement.equals(tail)) {
            tail = newElement;
        }
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        sentinelStart.setNext(sentinelEnd);
        sentinelEnd.setPrev(sentinelStart);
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
        Element currentElement = sentinelStart.getNext();
        int index = 0;
        while (!currentElement.equals(sentinelEnd)){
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
        return sentinelStart.getNext().equals(sentinelEnd);
    }

    private void remove(Element element){
        element.getPrev().setNext(element.getNext());
        element.getNext().setPrev(element.getPrev());
    }
    @Override
    public E remove(int index) {
        Element element = getElement(index);
        checkIfChangeOfHeadOrTailIsNeeded(element);
        remove(element);
        return element.getValue();
    }

    @Override
    public boolean remove(E value) {
        Element element = getElement(value);
        if(element != null) {
            checkIfChangeOfHeadOrTailIsNeeded(element);
            remove(element);
            return true;
        }
        return false;
    }

    private void checkIfChangeOfHeadOrTailIsNeeded(Element element){
        if(element.equals(head) && !element.getNext().equals(sentinelEnd)){
            head = element.getNext();
        }
        else if (element.equals(tail) && !element.getPrev().equals(sentinelStart)){
            tail = element.getPrev();
        }
        else if(element.getPrev().equals(sentinelStart) && element.getNext().equals(sentinelEnd)){
            head = null;
            tail = null;
//            head = sentinelStart;
//            tail = sentinelEnd;
        }
    }

    @Override
    public int size() {
        int size = 0;
        Element currentElement = sentinelStart.getNext();
        while (!currentElement.equals(sentinelEnd)){
            size++;
            currentElement = currentElement.getNext();
        }
        return size;
    }

    public void rotateLeft(int n){
        System.out.print("n: " + n);
        int size = this.size();
        if(size > 0) {
            n = n % size;
            if(n != 0) {
                Element nthElement = getElement(n);
                tail.setNext(head);
                head.setPrev(tail);

                if (!nthElement.getPrev().equals(sentinelStart))//==
                    tail = nthElement.getPrev();
                else
                    tail = nthElement;

                head = nthElement;
                connectHeadAndTailToSentinels();
            }
        }
    }

    private void connectHeadAndTailToSentinels(){
        tail.setNext(sentinelEnd);
        sentinelEnd.setPrev(tail);
        head.setPrev(sentinelStart);
        sentinelStart.setNext(head);
    }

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
        Element currentElement = sentinelStart.getNext();
        while (!currentElement.equals(sentinelEnd)){
            System.out.print(currentElement.getValue() + " ");
            currentElement = currentElement.getNext();
        }
        System.out.print("]");
        if(head!=null) {
            System.out.print(" glowa: " + head.getValue());
        }
        if(tail!=null) {
            System.out.println(", ogon: " + tail.getValue());
        }
    }
}
