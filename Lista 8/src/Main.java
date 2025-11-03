import java.util.Comparator;
import java.util.SortedSet;

public class Main {

    public static void main(String[] args) {
        BST<Integer> bst = new BST<>(Comparator.comparingInt(o -> o));

        bst.addNode(123);
        bst.addNode(78);
        bst.addNode(55);
        bst.addNode(3);
        bst.addNode(6);
        bst.addNode(99);
        bst.addNode(356);
        bst.addNode(245);
        bst.addNode(87);
        bst.addNode(554);
        bst.addNode(684);
        bst.addNode(312);
        bst.addNode(222);
        bst.addNode(2);
        bst.addNode(1);
        bst.addNode(221);
        bst.printTree();
        System.out.println("Max: " + bst.max());
        System.out.println("Min: " + bst.min());
        System.out.print("In order: ");
        bst.inOrderWalk(new IExecutor<Integer, Integer>() {
            @Override
            public void execute(Integer value) {
                System.out.print(value + " ");
            }

            @Override
            public Integer getResult() {
                return null;
            }
        });

        System.out.println("\nNastepnik 78: " + bst.findSuccessor(78));
        System.out.println("Nastepnik 123: " + bst.findSuccessor(123));
        System.out.println("Nastepnik 684: " + bst.findSuccessor(684));
        System.out.println("Nastepnik 312: " + bst.findSuccessor(312));

        System.out.println("\nUsuwanie 123:");
        bst.deleteNode(123);
        bst.printTree();

        System.out.println("\nUsuwanie 684:");
        bst.deleteNode(684);
        bst.printTree();

        System.out.println("\nUsuwanie 222:");
        bst.deleteNode(222);
        bst.printTree();

        System.out.println("\nUsuwanie 78:");
        bst.deleteNode(78);
        bst.printTree();

        System.out.println("\nUsuwanie 55:");
        bst.deleteNode(55);
        bst.printTree();


        System.out.println("\nNajbardziej niezrownowazone drzewo: ");
        BST<Integer> mostInbalancedTree = bst.mostInbalancedSubtree();
        mostInbalancedTree.printTree();

    }
}

//        bst.addNode(100);
//        bst.addNode(120);
//        bst.addNode(500);
//        bst.addNode(20);
//        bst.addNode(50);
//        bst.addNode(12);
//        bst.addNode(600);
//        bst.addNode(200);
//        bst.addNode(6);
//        bst.addNode(2);
//        bst.addNode(1);

//        bst.addNode(10);
//        bst.addNode(7);
//        bst.addNode(6);
//        bst.addNode(8);
//        bst.addNode(21);
//        bst.addNode(11);
//        bst.addNode(27);
//        bst.addNode(25);
//        bst.addNode(9);
