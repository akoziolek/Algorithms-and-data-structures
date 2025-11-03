package Algorithms.MergeSort;
import core.AbstractSortingAlgorithm;

import java.util.*;

public class MergeSort<T> extends AbstractSortingAlgorithm<T> {

    /*Jako kolejkę wykorzystaj klasę java.utils.LinkedList<T> (metody addFirst,
addLast, removeFirst, removeLast).
Pamiętaj, że dostęp do elementu listy dowiązaniowej ma złożoność O(n)!
     */

    private Queue<ArrayList<T>> queue;
    //to kolejke do srodka sortowania zeby nie mozna bylo naraz zmieniac takiej tablcicy

    public MergeSort(Comparator<? super T> comparator) {
        super(comparator);
        queue = new LinkedList<>();
    }


    @Override
    public List<T> sort(List<T> list) {
        int size = 0;

        for (T element : list) {
            queue.add(new ArrayList<>(Collections.singletonList(element)));
            size++;
        }

        if(size!=0) {
            for (int i = 1; i < size; i++) {
                merge(Objects.requireNonNull(queue.poll()), Objects.requireNonNull(queue.poll()));
            }

            ArrayList<T> result = queue.poll();
            list.clear();
            if (result != null) {
                list.addAll(result);
            }
        }

        return list;
    }

    private void merge(ArrayList<T> left, ArrayList<T> right) {

        ArrayList<T> result = new ArrayList<>();
        Iterator<T> iteratorLeft = left.iterator();
        Iterator<T> iteratorRight = right.iterator();
        T elementLeft = null;
        T elementRigth = null;
        boolean isNextRight = iteratorRight.hasNext();
        boolean isNextLeft = iteratorLeft.hasNext();

        if (isNextRight) {
            elementRigth = iteratorRight.next();
        }
        if (isNextLeft) {
            elementLeft = iteratorLeft.next();
        }


        while (isNextLeft && isNextRight) {
            if (compare(elementLeft, elementRigth) <= 0) {
                result.add(elementLeft);
                isNextLeft = iteratorLeft.hasNext();

                if (isNextLeft) {
                    elementLeft = iteratorLeft.next();
                }
                else{
                    result.add(elementRigth);
                    isNextRight = iteratorRight.hasNext();

                    while(isNextRight) {
                        result.add(iteratorRight.next());
                        isNextRight = iteratorRight.hasNext();
                    }
                }
            }
            else {
                result.add(elementRigth);
                isNextRight = iteratorRight.hasNext();

                if (isNextRight) {
                    elementRigth = iteratorRight.next();
                }
                else{
                    result.add(elementLeft);
                    isNextLeft = iteratorLeft.hasNext();

                    while(isNextLeft) {
                        result.add(iteratorLeft.next());
                        isNextLeft = iteratorLeft.hasNext();
                    }
                }
            }
        }
           queue.add(result);
    }

}
