
public class LinkedList {

    private static class Node {

        String data;
        Node nextNode;

        Node(String data) {
            this.data = data;
        }

    }

    private Node firstNode;
    private int size;

    public LinkedList() {
        firstNode = null;
        size = 0;
    }

    public boolean isEmpty() {
        return firstNode == null;
    }

    public void add(String data) {

        Node newNode = new Node(data);

        if (firstNode == null) {
            firstNode = newNode;
        } else {

            Node currentNode = firstNode;

            while (currentNode.nextNode != null) {
                currentNode = currentNode.nextNode;
            }

            currentNode.nextNode = newNode;

        }

        size++;

    }

    public String getFirst() {

        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }

        return firstNode.data;

    }

    public String get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node currentNode = firstNode;

        for (int indexPosition = 0; indexPosition < index; indexPosition++) {
            currentNode = currentNode.nextNode;
        }

        return currentNode.data;

    }

    public int size() {
        return size;
    }

    public void removeFirst() {

        if (isEmpty()) {
            throw new IllegalStateException("List is empty");
        }

        firstNode = firstNode.nextNode;
        size--;

    }

}

