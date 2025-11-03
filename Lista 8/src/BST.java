import java.util.*;

public class BST<T>{

    private class Node{
        private T value;
        private Node left;
        private Node right;

        public Node (T value){
            this.value = value;
        }

    }

    public class  MostInbalancedTree {
        private int biggestDifference;
        private Node parentNode;

        public MostInbalancedTree(int biggestDifference, Node parentNode) {
            this.biggestDifference = biggestDifference;
            this.parentNode = parentNode;
        }

    }

    private Node root;
    private final Comparator<T> comparator;

    public BST (Comparator<T> comparator){
        this.comparator = comparator;
    }

    //wartosci sie nie powtarzaja
    //rekurencyjnie
    private Node elementSearch(T value) throws NoSuchElementException{
        return elementSearch(root, value);
    }

    private Node elementSearch (Node node, T value) throws NoSuchElementException{
        if(node != null) {
            int comparisonResult = comparator.compare(node.value, value);

            if (comparisonResult > 0) {
                return elementSearch(node.left, value);
            }
            else if (comparisonResult < 0) {
                return elementSearch(node.right, value);
            }

            return node;
        }
        throw new NoSuchElementException();
    }

    //rekurencyjnie
    public T min () throws NoSuchElementException{
        if(root != null){
            return goLeft(root).value;
        }
        throw new NoSuchElementException();
    }

    private T min (Node node) throws NoSuchElementException{
        if(node != null){
            return goLeft(node).value;
        }
        throw new NoSuchElementException();
    }

    private Node goLeft (Node node){
        Node leftNode = node.left;

        if(leftNode != null){
            return goLeft(leftNode);
        }

        return node;
    }

    //rekurencyjnie
    public T max() throws NoSuchElementException{
        if(root != null){
            return goRight(root).value;
        }
        throw new NoSuchElementException();
    }

    private Node goRight (Node node){
        Node rightNode = node.right;

        if(rightNode != null){
            return goRight(rightNode);
        }

        return node;
    }


    //rekurencyjnie
    public <R> void inOrderWalk (IExecutor<T, R> executor){
        inOrderWalk(root, executor);
    }

    private <R> void inOrderWalk (Node node, IExecutor<T, R> executor){
        if(node != null){
            inOrderWalk(node.left, executor);
            executor.execute(node.value);
            inOrderWalk(node.right, executor);
        }
    }

    //iteracyjnie, no i to bedzie chyba w node

    public T findSuccessor (T value){
        return findSuccessor(root, value);
    }

    private T findSuccessor(Node node, T value){
        Node parentNode = null;
        while (node != null){
            int comparisonResult = comparator.compare(value, node.value);
            
            if(comparisonResult < 0 ){
                parentNode = node;
                node = node.left;
            }
            else if( comparisonResult > 0){
                node = node.right;
            }
            else{
                if(node.right != null) {
                    return min(node.right);
                }
                else{
                    if (parentNode != null) {
                        return parentNode.value;
                    }
                    return null;
                }
            }
        }
        return null;
    }

    //iteracyjnie
    public void addNode(T value) throws IllegalArgumentException{
        if(root == null){
            root = new Node(value);
        }
        else {
            Node currentNode = root;
            Queue<Node> queue = new ArrayDeque<>();
            queue.add(currentNode);

            while (!queue.isEmpty() && currentNode != null) {
                currentNode = queue.peek();
                int comparisonResult = comparator.compare(value, currentNode.value);

                if (comparisonResult > 0) {
                    currentNode = currentNode.right;
                }
                else if (comparisonResult < 0) {
                    currentNode = currentNode.left;
                }
                else{
                    throw new IllegalArgumentException();
                }

                if(currentNode != null) {
                    queue.poll();
                    queue.add(currentNode);
                }
                else{
                    currentNode = queue.poll();
                }
            }


            if(currentNode != null) {
                int comparisonResult = comparator.compare(currentNode.value, value);

                if (comparisonResult > 0) {
                    currentNode.left = new Node(value);
                }
                else {
                    currentNode.right = new Node(value);
                }
            }
        }

    }


    public void deleteNode(T value){
        Node currentNode = root;
        Node parentNode = currentNode;
        boolean wasRight = false;

        while(currentNode != null && !currentNode.value.equals(value)){
            int comparisonResult = comparator.compare(value, currentNode.value);
            parentNode = currentNode;

            if(comparisonResult < 0 ){
               wasRight = false;
               currentNode = currentNode.left;
            }
            else if(comparisonResult > 0){
                wasRight = true;
                currentNode = currentNode.right;
            }
        }

        if(currentNode != null){

            if(currentNode.left == null && currentNode.right == null){

                if(wasRight){
                    parentNode.right = null;
                }
                else{
                    parentNode.left = null;
                }

            }
            else if(currentNode.left != null && currentNode.right == null){

                if(wasRight){
                    parentNode.right = currentNode.left;
                }
                else{
                    parentNode.left = currentNode.left;
                }

            }
            else{
                Node min = currentNode.right;
                Node parentMin = currentNode;

                while (min.left != null) {
                    parentMin = min;
                    min = min.left;
                }

                if(currentNode.right != min) {
                    parentMin.left = min.right;
                }
                else{
                    parentNode.right = min.right;
                }

                currentNode.value = min.value;
            }
        }
        else{
            throw new NoSuchElementException();
        }
    }

    public void printByLevels(){
        if(root != null) {
            Queue<Node> nodes = new ArrayDeque<>();
            Node element;
            nodes.add(root);

            while (!nodes.isEmpty()) {
                element = nodes.poll();
                System.out.print(element.value + " ");

                if (element.left != null) {
                    nodes.add(element.left);
                }

                if (element.right != null) {
                    nodes.add(element.right);
                }
            }
            System.out.println();
        }
    }

    private  int treeDepth(Node node) {
        if (node == null)
            return 0;
        return Math.max(treeDepth(node.left), treeDepth(node.right)) + 1;
    }
    public BST<T> mostInbalancedSubtree(){
        if(root != null) {
            BST<T> bst = new BST<>(comparator);
            MostInbalancedTree mostInbalancedTree = new MostInbalancedTree(0, root);
            findMostInbalancedSubtree(mostInbalancedTree, root);
            preOrderWalkTreeCopy(bst, mostInbalancedTree.parentNode);
            return bst;
        }
        throw new NoSuchElementException();
    }

    private int findMostInbalancedSubtree(MostInbalancedTree mostInbalancedTree, Node currentNode){
        if(currentNode == null){
            return 0;
        }

        int leftHeight = findMostInbalancedSubtree(mostInbalancedTree, currentNode.left);
        int rightHeight = findMostInbalancedSubtree(mostInbalancedTree, currentNode.right);
        int difference = Math.abs(leftHeight - rightHeight);

        if(difference >= mostInbalancedTree.biggestDifference){
            mostInbalancedTree.biggestDifference = difference;
            mostInbalancedTree.parentNode = currentNode;
        }

        return Math.max(leftHeight, rightHeight) + 1;
    }


    public void printTree() {
        printLevel(Collections.singletonList(root), 1, treeDepth(root));
    }

    private void printLevel(List<Node> nodes, int level, int maxLevel) {
        if (nodes.isEmpty() || areAllElementsNull(nodes))
            return;

        int floor = maxLevel - level;
        int firstSpaces = (int) Math.ceil(Math.pow(2, (floor)) - 1);
        int betweenSpaces = (int) Math.floor(Math.pow(2, (floor + 1)) - 1);

        System.out.print(" ".repeat(firstSpaces));

        ArrayList<Node> newNodes = new ArrayList<Node>();
        for (Node node : nodes) {
            if (node != null) {
                System.out.print(node.value);
                newNodes.add(node.left);
                newNodes.add(node.right);
            } else {
                newNodes.add(null);
                newNodes.add(null);
                System.out.print(" ");
            }

            System.out.print(" ".repeat(betweenSpaces));
        }
        System.out.println();

        printLevel(newNodes, level + 1, maxLevel);
    }

    private static <T> boolean areAllElementsNull(List<T> list) {
        for (Object object : list) {
            if (object != null)
                return false;
        }

        return true;
    }

    private <R> void preOrderWalkTreeCopy (BST<T> tree, Node node){
        preOrderWalkTreeCopy(node, tree);
    }

    private <R> void preOrderWalkTreeCopy(Node node, BST<T> tree){
        if(node != null){
            tree.addNode(node.value);
            preOrderWalkTreeCopy(node.left, tree);
            preOrderWalkTreeCopy(node.right, tree);
        }
    }
}
