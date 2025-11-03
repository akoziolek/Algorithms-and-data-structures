import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        BinaryMaxHeap<Integer> binaryHeap = new BinaryMaxHeap<>(Comparator.comparingInt(o -> o));

        binaryHeap.addElement(3);
        binaryHeap.addElement(5);
        binaryHeap.addElement(15);
        binaryHeap.addElement(4);
        binaryHeap.addElement(7);
        binaryHeap.addElement(1);
        binaryHeap.addElement(4);
        binaryHeap.addElement(37);
        binaryHeap.addElement(54);
        binaryHeap.addElement(12);
        binaryHeap.addElement(41);
        binaryHeap.addElement(73);
        binaryHeap.addElement(19);
        binaryHeap.addElement(34);
        binaryHeap.addElement(66);
        binaryHeap.addElement(40);
        binaryHeap.addElement(84);
        binaryHeap.addElement(42);
        binaryHeap.addElement(61);
        binaryHeap.addElement(93);
        binaryHeap.addElement(39);
        binaryHeap.addElement(70);
        binaryHeap.widePrint();
        System.out.println();
        binaryHeap.printTree();
        //System.out.println(binaryHeap.Min());
        System.out.println("\n" +binaryHeap.maximum());
        binaryHeap.widePrint2();
        System.out.println("\n" +binaryHeap.maximum());
        binaryHeap.widePrint2();
        System.out.println("\n" +binaryHeap.maximum());
        binaryHeap.widePrint2();
        System.out.println("\n" +binaryHeap.maximum());
        binaryHeap.widePrint2();


        binaryHeap.clear();
        binaryHeap.widePrint();

//        binaryHeap.addElement(null);
//        binaryHeap.widePrint();
    }
}