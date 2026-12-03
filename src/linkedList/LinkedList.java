package linkedList;

public class LinkedList {

    private Node first;
    private Node last;
    private int count;

    public LinkedList() {
        first = null;
        last = null;
        count = 0;
    }

    public void addFirst(int value) {
        Node node = new Node(value);
        if (isEmpty()) {
            first = node;
            last = node;
        } else {
            node.next = first;
            first = node;
        }
        count++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (isEmpty()) {
            first = node;
            last = node;
        } else {
            last.next = node;
            last = node;
        }
        count++;
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Linked list is empty");
        }

        int value = first.value;
        first = first.next;
        count--;
        if (count == 0) {
            last = null;
        }
        return value;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Linked list is empty");
        }

        int value = last.value;
        if (first == last) {
            first = null;
            last = null;
        } else {
            Node current = first;
            while (current.next != last) {
                current = current.next;
            }
            current.next = null;
            last = current;
        }
        count--;
        return value;
    }

    public int get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node current = first;
        for (int position = 0; position < index; position++) {
            current = current.next;
        }
        return current.value;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private class Node {
        private int value;
        private Node next;

        private Node(int value) {
            this.value = value;
            next = null;
        }
    }
}
