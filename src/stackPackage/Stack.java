package stackPackage;

public class Stack {

    private int[] array;
    private int count;

    public Stack(int size) {
        array = new int[size];
        count = -1;
    }

    public void push(int value) {
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }

        array[++count] = value;
    }


    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return array[count--];
    }


    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return array[count];
    }


    public boolean isEmpty() {
        return count == -1;
    }

    public boolean isFull() {
        return count == array.length - 1;
    }


    public int size() {
        return count + 1;
    }
}