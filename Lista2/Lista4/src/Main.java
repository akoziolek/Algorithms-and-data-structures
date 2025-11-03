public class Main {
    public static void main(String[] args) {
//        TwoWayLinkedList<String> list =  new TwoWayLinkedList<>();
//
//        list.printList();
//
//        list.add("a");
//        list.add("b");
//        list.add("c");
//        list.printList();
//
//        System.out.println(list.indexOf("c"));
//        System.out.println(list.contains("f"));
//        System.out.println(list.isEmpty());
//        System.out.println(list.size());
//
//        list.set(2,"f");
//        list.printList();
//
//        list.add(2, "g");
//        list.printList();
//
//        System.out.println(list.remove("a"));
//        list.printList();
//        System.out.println(list.remove("j"));
//        list.printList();
//
//        System.out.println(list.remove(1));
//        list.printList();
//
//
//        list.clear();
//        list.printList();
//        System.out.println(list.isEmpty());
//
//        System.out.println();
//        System.out.println();

        TwoWayLinkedList2<String> list2 =  new TwoWayLinkedList2<>();

        list2.printList();

        list2.add("a");
        list2.printList();
        list2.add(0,"w");
        list2.printList();
        list2.add("b");
        list2.add("c");
        list2.printList();

        System.out.println(list2.indexOf("c"));
        System.out.println(list2.contains("f"));
        System.out.println(list2.isEmpty());
        System.out.println(list2.size());

        list2.set(2,"f");
        list2.printList();

        list2.add(2, "g");
        list2.printList();

        System.out.println(list2.remove("a"));
        list2.printList();
        System.out.println(list2.remove("j"));
        list2.printList();

        System.out.println(list2.remove(1));
        list2.printList();


        list2.clear();
        list2.printList();
        System.out.println(list2.isEmpty());

        list2.add("a");
        list2.add("b");
        list2.add("c");
        list2.add("d");
        list2.add("e");
        list2.printList();


        System.out.println("\nObracanie tablicy:");
        list2.rotateLeft(0);
        list2.printList();

        list2.rotateLeft(3);
        list2.printList();

        list2.add("k");
        list2.printList();
        list2.rotateLeft(2);
        list2.printList();

        list2.clear();
        list2.rotateLeft(8);
        list2.printList();
        System.out.println();

        list2.add("j");
        list2.printList();
        list2.rotateLeft(2);
        list2.printList();

        list2.add("w");
        list2.printList();
        list2.rotateLeft(1);
        list2.printList();
    }
}