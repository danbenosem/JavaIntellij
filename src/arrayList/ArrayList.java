package arrayList;

public class ArrayList {

    private int[] array;
    private int count;

    public ArrayList(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("ArrayList size cannot be negative");
        }

        array = new int[size];
        count = 0;
    }

    public void addElement(int value) {
        if (isFull()) {
            resize();
        }

        array[count++] = value;
    }


    public int getElement(int index) {
        if (index < 0 || index >= count) {
            throw new RuntimeException("Invalid index");
        }

        return array[index];
    }

    public void set(int index, int value) {
        if (index < 0 || index >= count) {
            throw new RuntimeException("Invalid index");
        }

        array[index] = value;
    }


    public void remove(int index) {
        if (index < 0 || index >= count) {
            throw new RuntimeException("Invalid index");
        }

        for (int index2 = index; index2 < count - 1; index2++) {
            array[index2] = array[index2 + 1];
        }

        count--;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == array.length;
    }

    private void resize() {
        int newSize = array.length * 2;
        if (newSize == 0) {
            newSize = 1;
        }

        int[] newArray = new int[newSize];

        for (int index = 0; index < count; index++) {
            newArray[index] = array[index];
        }

        array = newArray;
    }
}
