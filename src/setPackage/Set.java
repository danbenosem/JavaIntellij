package setPackage;

public class Set {

    private int[] values;
    private int count;

    public Set(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Set capacity cannot be negative");
        }

        values = new int[capacity];
        count = 0;
    }

    public boolean add(int value) {
        if (contains(value)) {
            return false;
        }

        if (count == values.length) {
            resize();
        }

        values[count] = value;
        count++;
        return true;
    }

    public boolean contains(int value) {
        for (int index = 0; index < count; index++) {
            if (values[index] == value) {
                return true;
            }
        }

        return false;
    }

    public boolean remove(int value) {
        for (int index = 0; index < count; index++) {
            if (values[index] == value) {
                for (int next = index; next < count - 1; next++) {
                    values[next] = values[next + 1];
                }
                count--;
                return true;
            }
        }

        return false;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void resize() {
        int newSize = values.length * 2;
        if (newSize == 0) {
            newSize = 1;
        }

        int[] newValues = new int[newSize];
        for (int index = 0; index < count; index++) {
            newValues[index] = values[index];
        }
        values = newValues;
    }
}
