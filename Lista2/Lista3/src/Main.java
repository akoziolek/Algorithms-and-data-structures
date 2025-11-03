public class Main {
    public static void main(String[] args) {
//        OneWayCompressingList<Integer> compressingList = new OneWayCompressingList<>(3);
//        compressingList.add(3);
//        compressingList.add(2);
//        compressingList.add(4);
//        compressingList.add(7);
//        compressingList.add(2,13);
//        //System.out.println(compressingList.get(5).toString());
//        compressingList.printList();
//        compressingList.remove(3);
//        compressingList.printList();
//
//        OneWayCompressingList<String> compressingList2 = new OneWayCompressingList<>(4);
//        compressingList2.add("a");
//        compressingList2.add("b");
//        compressingList2.add("w");
//        compressingList2.add("j");
//        compressingList2.add("o");
//        compressingList2.add("d");
//        compressingList2.add("e");
//        compressingList2.printList();
//        compressingList2.remove(6);
//        compressingList2.printList();
//        compressingList2.remove(4);
//        compressingList2.printList();
//        System.out.println(compressingList2.contains("d"));
//        compressingList2.add(3, "g");
        //System.out.println(compressingList.get(5).toString());
        //compressingList2.printList();
//       compressingList2.remove("j");
//        compressingList2.remove("a");
//        compressingList2.remove("w");
//        compressingList2.remove("b");
//        compressingList2.printList();
//        compressingList2.remove("d");
//        compressingList2.printList();
//        compressingList2.remove("g");
//        compressingList2.printList();
//        compressingList2.add("wo");
////        compressingList2.printList();
////        compressingList2.remove(3);
////        compressingList2.printList();
//        compressingList2.set(5,"oj");
//        compressingList2.printList();

//        OneWayCompressingList compressingList3 = new OneWayCompressingList<>(1);
//        compressingList3.add("aj");
//        compressingList3.printList();
//        compressingList3.add("oj");
//        compressingList3.printList();
//        compressingList3.add("boj");
//        compressingList3.printList();
//        compressingList3.add(0, "ha");
//        compressingList3.printList();
//        compressingList3.remove(3);
//        compressingList3.printList();
//        compressingList3.remove("aj");
//        compressingList3.printList();


        OneWayCompressingList<String> compressingList1 = new OneWayCompressingList<>(3);
        compressingList1.add("a");
        compressingList1.add("b");
        compressingList1.add("d");
        compressingList1.add("j");
        compressingList1.add("b");
        compressingList1.add("a");
        compressingList1.add("q");
//        compressingList1.add("d");
//        compressingList1.add("c");
//        compressingList1.add("b");
//        compressingList1.add("a");
        compressingList1.printList();
        System.out.println(compressingList1.palindromeBreakIndex());
    }
}