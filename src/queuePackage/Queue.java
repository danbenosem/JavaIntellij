package queuePackage;

public class Queue {

    private int[] array;
    private int size;
    private int currentPointer;

    public Queue(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Queue size must be at least 1");
        }

        this.size = size;
        array = new int[size];
        currentPointer = 0;
    }

    public boolean isEmpty() {
        return currentPointer == 0;
    }

    public boolean isFull() {
        return currentPointer == size;
    }

    public void push(int element) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }

        array[currentPointer] = element;
        currentPointer++;
    }

    public int remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        int removedElement = array[0];
        for (int index = 0; index < currentPointer - 1; index++) {
            array[index] = array[index + 1];
        }

        currentPointer--;
        return removedElement;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return array[0];
    }

    public int getCurrentPointer() {
        return currentPointer;
    }
}
