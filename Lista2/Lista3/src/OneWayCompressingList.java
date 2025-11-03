import java.util.*;

public class OneWayCompressingList<E> implements IList<E>{
    private int C;
    private int numberOfArrayElements = 0;
    private Stack<E> stack1;
    private Stack<E> stack2;

    public OneWayCompressingList(int C){
        this.C = C;
    }

    //w osobnych klasach elementy i tam wiecej metod, wtedy nie zmienia sie kodu a klase
    private abstract class Element{
        private Element next;
        public Element getNext() {
            return next;
        }
        public void setNext(Element next) {
            this.next = next;
        }
        public abstract void addElementToStack(Stack<E> stack);
        public String toString() {
            return null;
        }
    }


    private class ArrayElement extends Element{
        private E[] array;

        ArrayElement(E[] array){
            this.array = array;
            numberOfArrayElements++;
        }

        public String toString(){
            return Arrays.toString(array);
        }
        public void addElementToStack(Stack<E> stack){
            for(int i=0; i<array.length; i++){
                stack.push(array[i]);
            }
        }

    }


    private class NormalElement extends Element{
        private E value;

        NormalElement(E data){
            this.value=data;
        }
        NormalElement(){}

        public E getValue() {
            return value;
        }
        public void setValue(E value) {
            this.value = value;
        }

        public String toString(){
            return value.toString();
        }

        @Override
        public void addElementToStack(Stack<E> stack) {
            stack.push(value);
        }
    }

    Element head=null;

    private Element getElement(int index){
        Element actElem=head.getNext();
        while(index>0 && actElem!=null){
            index--;
            actElem=actElem.getNext();
        }
        return actElem;
    }

    public void printList(){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[ ");
        if(size()!=0) {
            for (int i = 0; i < size(); i++) {
                stringBuilder.append(getElement(i).toString() + ", ");
            }
            stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length());
            stringBuilder.append(" ]");
            System.out.println(stringBuilder);
        }else{
            System.out.println("[]");
        }
    }

    public int findElement(Element e) throws NoSuchElementException{
        Element act = head.getNext();
        for(int i=0; i<size(); i++){
            if(act.equals(e)){
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    public boolean checkIfCompressionIsNedeed(){
        if(C>=0){return size()-numberOfArrayElements >= C;}
        else return false;
    }

    public boolean checkIfDeompressionIsNedeed(E[] array){
        if(C>=0) {
            if (C % 2 != 0) {
                return array.length < C / 2;
            }
            return array.length <= C / 2;
        }
        return false;
    }

    //private?
    @SuppressWarnings("unchecked")
    public void compress(){
        E[] decompressedElements = (E[]) new Object[C];
        int index=C-1;
        for(int i=size()-1; i>=0; i--){
            if(getElement(i) instanceof NormalElement && index < C){
                decompressedElements[index] = ((NormalElement) getElement(i)).getValue();
                index--;
                if(i==0){
                    if(size()==1) {
                        head.setNext(null);
                    }
                    else{
                        head.setNext(getElement(i).next);
                    }
                }
                else if(i+1==size()){
                    getElement(i-1).setNext(null);
                }
                else{
                    getElement(i-1).setNext(getElement(i).next);
                }
            }
        }
        ArrayElement compressedElement = new ArrayElement(decompressedElements);

        if(size()==0) {
            head.setNext(compressedElement);
        }
        else{
            getElement(size()-1).setNext(compressedElement);
        }

    }

    public void decompress(E[] array){
        for (int i = 0; i < array.length; i++) {
            add(array[i]);
        }
        numberOfArrayElements--;

    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean add(E value) throws IllegalArgumentException{
        if(head == null){
            head = new NormalElement();
            if(C>1) {
                head.setNext(new NormalElement(value));
            }else{
                head.setNext(new ArrayElement((E[])new Object[]{value}));
            }
            return true;
        }

        Element tail = head;
        if(C>1) {
            Element newElem = new NormalElement(value);
            int index = 0;

            while (tail.getNext() != null) {
                if (!(tail.getNext() instanceof ArrayElement)) {
                    tail = tail.getNext();
                    index++;
                } else {
                    break;
                }
            }

            if (tail.getNext() instanceof ArrayElement) {
                newElem.setNext(tail.getNext());
                tail.setNext(newElem);
            } else {
                tail.setNext(newElem);
            }

            if (checkIfCompressionIsNedeed()) {
                compress();
            }

            return true;
        }
        else if(C==1){
            ArrayElement newElem = new ArrayElement((E[])new Object[]{value});
            while (tail.getNext() != null) {
                tail = tail.getNext();
            }
            tail.setNext(newElem);
            return true;
        }
        throw new IllegalArgumentException();
    }

    @Override
    public boolean add(int index, E value) throws IllegalStateException{
        if(C>=1 && size()-numberOfArrayElements>=index) {
            if (index < 0) return false;
            Element newElem = null;
            if (C > 1) {
                newElem = new NormalElement(value);
            } else if (C == 1) {
                newElem = new ArrayElement((E[]) new Object[]{value});
            }

            if (index == 0) {
                newElem.setNext(head.getNext());
                head.setNext(newElem);
                return true;
            }

            Element actElem = getElement(index - 1);
            if (actElem == null) {
                return false;
            }
            newElem.setNext(actElem.getNext());
            actElem.setNext(newElem);

            if (checkIfCompressionIsNedeed()) {
                compress();
            }
            return true;
        }
        else{
            throw new IllegalStateException();
        }
    }

    @Override
    public void clear() {
        head.setNext(null);
    }

    //czy sie przyda w usuwaniu?
    @Override
    public boolean contains(E value) {
        if (head == null)
            return false;
        Element actElem = head.getNext();
        if (actElem.equals(value)) {
            return true;
        }
        else{
            while (actElem != null) {
                if (actElem instanceof NormalElement) {
                    if (((NormalElement) actElem).getValue().equals(value)) {
                        return true;
                    }
                } else {
                    for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                        if (((ArrayElement) actElem).array[i].equals(value)) {
                            return true;
                        }
                    }
                }
                actElem = actElem.getNext();
            }
        }

        return false;
    }

    @Override
    public E get(int index) throws NoSuchElementException {
        Element actElem=head.getNext();
        E value = null;
        while(index>=0 && actElem!=null){
            if(actElem instanceof NormalElement) {
                value = ((NormalElement) actElem).value;
                index--;
            }
            else{
                for(int i=0; i<((ArrayElement)actElem).array.length; i++){
                    if(index>=0) {
                        index--;
                        value = ((ArrayElement) actElem).array[i];
                    }
                }
            }
            actElem=actElem.getNext();

            if(index==-1){
                return value;
            }
        }
        throw new NoSuchElementException();
    }

    //if gdy
    public int isElementInArray(int index, E[] array) throws IllegalArgumentException, NoSuchElementException{
        int lookedIndex = -1;
        if (index < size() && size()>0) {
            for (int i = 0; i < array.length; i++) {
                if (index == 0) {
                    return i;
                }
            }
            throw new NoSuchElementException();
        }
        else{
                throw new IllegalArgumentException();
            }
    }

    @Override
    public E set(int index, E value) throws IllegalArgumentException{
        if((index<size() && index>=0) || size()==0) {
            E prev = null;
            Element curr = null;
            boolean wasFound = false;
            if (index == 0 && head.getNext() instanceof NormalElement) {
                prev=((NormalElement) head.getNext()).getValue();
                curr = new NormalElement(value);
                curr.setNext(head.getNext().getNext());
                head.setNext(curr);
                return prev;
            } else {
                Element prevElem = head;
                Element actElem = head.getNext();
                while (actElem != null && !wasFound) {
                    if (actElem instanceof ArrayElement) {
                        int ind = 0;
                        for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                            if (index == 0) {
                                ((ArrayElement) actElem).array[i] = value;
                                wasFound = true;
                                ind = i;
                                break;
                            }
                            index--;
                        }
                        if (wasFound) {
                            ((ArrayElement) actElem).array[ind] = value;
                            return prev;
                        }

                    }
                    if (index != 0) {
                        actElem = actElem.getNext();
                        prevElem = prevElem.getNext();
                        index--;
                    } else {
                        wasFound = true;
                    }
                }
                if (actElem != null) {
                    prev = ((NormalElement) actElem).getValue();
                    ((NormalElement) actElem).setValue(value);
                }
            }
            return prev;
        }else{
            throw new IllegalArgumentException();
        }
    }

    @Override
    public int indexOf(E value) {
        int pos=0;
        Element actElem=head.getNext();
        while(actElem!=null) {
            if(actElem instanceof NormalElement){
                if(((NormalElement) actElem).getValue().equals(value)) {
                    return pos;
                }
            }else{
                for(int i=0; i< ((ArrayElement)actElem).array.length; i++){
                    if (((ArrayElement) actElem).array[i].equals(value)) {
                        return pos;
                    }
                }
            }
            pos++;
            actElem=actElem.getNext();
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return head.getNext() == null;
    }

    //ma zwracac E
    @SuppressWarnings("unchecked")
    @Override
    public E remove(int index) {
        E value = null;
        boolean wasFound = false;
        if (index==0 && head.getNext() instanceof NormalElement) {
            head.setNext(head.getNext().getNext());
        }else {
            Element prevElem = head;
            Element actElem = head.getNext();
            while (actElem != null && !wasFound) {
                if(actElem instanceof ArrayElement){
                    int pos = 0;
                    int ind = 0;
                    for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                        if(C>1) {
                            if (index == 0) {
                                value = ((ArrayElement) actElem).array[i];
                                wasFound = true;
                                ind = i;
                                break;
                            }
                            index--;
                        }
                        else{
                            if(index == 0){
                                wasFound = true;
                                prevElem.setNext(actElem.getNext());
                                break;
                            }
                        }
                    }
                    if(wasFound && ((ArrayElement) actElem).array.length>1){
                        E[] tempArray = (E[]) new Object[((ArrayElement) actElem).array.length - 1];
                        for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                            if (!(i==ind)) {
                                tempArray[pos] = ((ArrayElement) actElem).array[i];
                                pos++;
                            }
                        }
                        ((ArrayElement) actElem).array = tempArray;
                        if(checkIfDeompressionIsNedeed(((ArrayElement) actElem).array)){
                            decompress(((ArrayElement) actElem).array);
                            getElement(index+((size()-numberOfArrayElements-tempArray.length-1)%C)).setNext(actElem.getNext());
                        }
                        return value;
                    }

                }
                if(index!=0) {
                    actElem = actElem.getNext();
                    prevElem = prevElem.getNext();
                    index--;
                }else{
                    //value = ((NormalElement)actElem).getValue();
                    wasFound = true;
                }
            }
            if(actElem!=null) {
                prevElem.setNext(actElem.getNext());
            }else{
                prevElem.setNext(null);
            }
        }
        return value;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean remove(E value) {
        if (head == null)
            return false;
        Element actElem = head.getNext();
        int elementIndex = 0;
        if (actElem == null && actElem.equals(value)) {
            head.setNext(null);
            return true;
        }
        else{

        while (actElem != null) {
            if (actElem instanceof NormalElement) {
                if (((NormalElement) actElem).getValue().equals(value)) {
                    getElement(elementIndex-1).setNext(actElem.getNext());
                    return true;
                }
            } else {
                int pos = 0;
                boolean isFound = false;
                for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                    if (((ArrayElement) actElem).array[i].equals(value)) {
                        isFound = true;
                        break;
                    }
                }
                if (isFound) {
                    E[] tempArray = (E[]) new Object[((ArrayElement) actElem).array.length - 1];
                    for (int i = 0; i < ((ArrayElement) actElem).array.length; i++) {
                        if (!((ArrayElement) actElem).array[i].equals(value)) {
                            tempArray[pos] = ((ArrayElement) actElem).array[i];
                            pos++;
                        }
                    }
                    ((ArrayElement) actElem).array = tempArray;

                    if(((ArrayElement) actElem).array.length == 0){
                        if(elementIndex+tempArray.length-1>=0) {
                            getElement(elementIndex + tempArray.length - 1).setNext(actElem.getNext());
                        }
                        else if(elementIndex+tempArray.length-1==-1){
                            head.setNext(actElem.getNext());
                        }
                    }

                    else if(checkIfDeompressionIsNedeed(((ArrayElement) actElem).array)){
                        decompress(((ArrayElement) actElem).array);
                        getElement(elementIndex+tempArray.length-1).setNext(actElem.getNext());
                    }
                        return true;

                }

            }
            elementIndex++;
            actElem = actElem.getNext();
        }
        }

        return true;
    }

    @Override
    public int size() {
        int sum = 0;
        Element actElem=head.getNext();
        while(actElem!=null){
            sum++;
            actElem=actElem.getNext();
        }
        return sum;
    }

    public int numberOfElements() {
        int sum = 0;
        Element actElem=head.getNext();
        while(actElem!=null){
            if(actElem instanceof ArrayElement){
                for(int i=0; i< ((ArrayElement)actElem).array.length; i++){
                   sum++;
                }
            }
            else {
                sum++;
            }
            actElem=actElem.getNext();
        }
        return sum;
    }

    @Override
    public Iterator<E> iterator() {
        return null;
    }

    @Override
    public ListIterator<E> listIterator() {
        return null;
    }

    public int palindromeBreakIndex(){
        Element currentElement = head.getNext();
        stack1 = new Stack<>();
        stack2 = new Stack<>();
        Stack<E> tempStack = new Stack<>();

        while (currentElement != null){
            currentElement.addElementToStack(stack1);//przy tablicy jest ON2
            currentElement.addElementToStack(tempStack);
            currentElement = currentElement.getNext();
        }

        stack2 = reverseStack(tempStack);
        int index=0;

        while(!stack1.isEmpty()){
            if(stack1.pop().equals(stack2.pop())){
                index++;
            }else{
                return index;
            }
        }

        return -1;
    }

    public Stack<E> reverseStack(Stack<E> stack){
        Stack<E> reversedStack = new Stack<>();
        while (!stack.isEmpty()){
            reversedStack.push(stack.pop());
        }
        return reversedStack;
    }
}
