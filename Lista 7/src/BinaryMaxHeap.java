
import java.util.*;

//Lista 8 wartosci sie nie powtarzaja
public class BinaryMaxHeap<T> implements BinaryHeap<T> {

    private class Node{
        T value;
        Node left;
        Node right;

        Node(T value) throws IllegalArgumentException{
            if(value == null){
                throw new IllegalArgumentException();
            }
            else {
                this.value = value;
            }
        }

        public String toString(){
            return value.toString();
        }

    }

    private final Comparator<T> comparator;
    private Node root;
    private int endIndex;

    public BinaryMaxHeap(Comparator<T> comparator){
        this.comparator = comparator;
        root = null;
        endIndex = 0;
    }

    private Node goToNextNode(char direction, Node currentElement){
        if (direction == '1') {
            return currentElement.right;
        }
        else {
            return currentElement.left;
        }
    }

    private void setNextNode(char direction, Node currentElement, Node newNode){
        if(direction == '1'){
            currentElement.right = newNode;
        }
        else{
            currentElement.left = newNode;
        }
    }

    private void swap(Node parentElement, Node childElement){
        T tempValue = parentElement.value;
        parentElement.value = childElement.value;
        childElement.value = tempValue;
    }

    @Override
    public void clear() {
        clearAll(root);
        root = null;
        endIndex = 0;
    }


    private void clearAll(Node node){
        if(node != null){
            clearAll(node.left);
            node.left = null;
            clearAll(node.right);
            node.right = null;
        }
    }


    @Override
    public void addElement(T value) throws IllegalArgumentException{
        try {
            Node node = new Node(value);
            endIndex++;
            if (endIndex == 1) {
                root = node;
            } else {
                char[] path = Integer.toBinaryString(endIndex).toCharArray();
                findEmptyPlace(path, path.length, 1, root, value);
            }
        }
        catch(IllegalArgumentException e){
            e.printStackTrace();
        }
    }


    private void findEmptyPlace(char[] path, int pathLength, Integer index, Node currentElement, T value){
        if(index == pathLength-1){
            Node node = new Node(value);
            setNextNode(path[index], currentElement, node);
            fixNodes(path, index, currentElement);
        }
        else {
            Node parentElement = currentElement;
            currentElement = goToNextNode(path[index], currentElement);

            findEmptyPlace(path, pathLength, index+1, currentElement, value);
            fixNodes(path, index, parentElement);
        }

    }

    private void fixNodes(char[] path, Integer index, Node parentElement){
        Node childElement = goToNextNode(path[index], parentElement);

        if(comparator.compare(parentElement.value, childElement.value) < 0) {
            swap(parentElement, childElement);
        }
    }

    @Override
    public T maximum() throws NoSuchElementException{
        if(root == null){
            throw new NoSuchElementException();
        }

        T value = root.value;

        if(root.left == null){
            root = null;
        }
        else {
            root.value = removeLastElement().value;
            Node nextNode;
            if (root.left != null) {
                nextNode = root.left;
                if (root.right != null) {
                    if (comparator.compare(nextNode.value, root.right.value) < 0) {
                        nextNode = root.right;
                    }
                }
                swap(root, nextNode);
                repairTree(nextNode);
            }

        }

        endIndex--;
        return value;
    }


    private void repairTree(Node element){
        if(element.left != null) {
            if(element.right != null && comparator.compare(element.left.value, element.right.value) < 0){
                if (comparator.compare(element.value, element.right.value) < 0) {
                    swap(element, element.right);
                    repairTree(element.right);
                }
            }
            else{
                if (comparator.compare(element.value, element.left.value) < 0) {
                    swap(element, element.left);
                    repairTree(element.left);
                }
            }
        }
    }

    private Node removeLastElement(){
        if(root != null) {
            char[] path = Integer.toBinaryString(endIndex).toCharArray();
            Node currentNode = root;
            int i;
            for(i = 1; i < path.length-1; i++){
                currentNode = goToNextNode(path[i], currentNode);
            }

            Node parentNode = currentNode;
            if(path[i] == '1'){
                currentNode = currentNode.right;
                parentNode.right = null;
            }
            else{
                currentNode = currentNode.left;
                parentNode.left = null;
            }

            return currentNode;
        }
        throw new NoSuchElementException();
    }

    public void widePrint(){
        if(root != null){
            System.out.print(root.value + " ");
            printChildren(new ArrayList<>(List.of(root)));
        }
    }

    private void printChildren(ArrayList<Node> parents){
        ArrayList<Node> children = new ArrayList<>();
        Node element;

        for(Node node : parents){
            element = node.left;
            if(element != null){
                printAndAddElement(children, element);
                element = node.right;

                if(element != null){
                    printAndAddElement(children, element);
                }
            }
        }

        if(!children.isEmpty()){
            printChildren(children);
        }
    }




    public void widePrint2(){
        Queue<Node> nodes = new ArrayDeque<>();
        Node element;
        Node childrenElement;
        nodes.add(root);

        while(!nodes.isEmpty()){
            element = nodes.poll();
            System.out.print(element.value + " ");
            childrenElement = element.left;

            if(childrenElement != null) {
                nodes.add(childrenElement);
                childrenElement = element.right;

                if(childrenElement != null){
                    nodes.add(childrenElement);
                }
            }
        }

    }

    private void printAndAddElement(ArrayList<Node> arrayList, Node element){
        System.out.print(element.value + " ");
        arrayList.add(element);
    }






















    @SuppressWarnings("unchecked")
    public T[] printArrayTree(){
        T[] tree = (T[]) new Object[endIndex];
        if(root != null){
            tree[0] = root.value;
            addChildNodes(0, root, tree);
        }
        return tree;
    }

    public void printTree(){
        if(root != null) {
            T[] tree = printArrayTree();
            int power = findTreeDepth();
            int firstSpaces = (int) Math.pow(2, power)-1;
            int betweenSpaces;
            int treeSize = tree.length;
            int numberOfAddedElements = 1;
            StringBuilder stringBuilder = new StringBuilder();

            stringBuilder.append(" ".repeat(firstSpaces));
            stringBuilder.append(root.value);
            power--;

            System.out.println(stringBuilder +"\n");

            for (int i = 1; i < treeSize; i += numberOfAddedElements) {

                numberOfAddedElements *= 2;
                betweenSpaces = (int) Math.pow(2, (power + 1)) -1;
                firstSpaces = (int) Math.pow(2, power)-1;

                stringBuilder = new StringBuilder();
                stringBuilder.append(" ".repeat(firstSpaces));

                for (int k = i; k < treeSize && k < i + numberOfAddedElements; k++) {
                    addElementToALine(betweenSpaces, tree[k], stringBuilder);
                }

                power--;
                System.out.println(stringBuilder + "\n");
            }
        }
    }

    private void addElementToALine(int numberOfSpacesBetween, T value, StringBuilder string){
        string.append(value);
        string.append(" ".repeat(numberOfSpacesBetween));
    }


    private int findTreeDepth(){
        Node currentNode = root;
        int depth = 0;
        while (currentNode != null){
            currentNode = currentNode.left;
            depth++;
        }
        return depth;
    }


    private void addChildNodes(int parentIndex, Node parent, T[] tree){
        if(parent != null){
            int leftIndex = 2*parentIndex+1;
            Node leftNode = parent.left;
            if(leftNode != null) {
                tree[leftIndex] = leftNode.value;

                //jezeli lewy nie istnieje to prawy tez na pewno nie
                Node rightNode = parent.right;
                if(rightNode != null) {
                    tree[leftIndex + 1] = parent.right.value;
                }
            }

            addChildNodes(leftIndex, parent.left, tree);
            addChildNodes(leftIndex+1, parent.right, tree);
        }
    }
}
