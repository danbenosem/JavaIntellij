package mapPackage;

public class Map {

    private String[] keys;
    private int[] values;
    private int count;

    public Map(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Map capacity cannot be negative");
        }

        keys = new String[capacity];
        values = new int[capacity];
        count = 0;
    }

    public void put(String key, int value) {
        if (key == null) {
            throw new IllegalArgumentException("Map key cannot be null");
        }

        int index = findKey(key);
        if (index >= 0) {
            values[index] = value;
            return;
        }

        if (count == keys.length) {
            resize();
        }

        keys[count] = key;
        values[count] = value;
        count++;
    }

    public int get(String key) {
        int index = findKey(key);
        if (index < 0) {
            throw new IllegalArgumentException("Map key was not found");
        }

        return values[index];
    }

    public boolean containsKey(String key) {
        return findKey(key) >= 0;
    }

    public boolean remove(String key) {
        int index = findKey(key);
        if (index < 0) {
            return false;
        }

        for (int next = index; next < count - 1; next++) {
            keys[next] = keys[next + 1];
            values[next] = values[next + 1];
        }

        count--;
        keys[count] = null;
        return true;
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private int findKey(String key) {
        if (key == null) {
            return -1;
        }

        for (int index = 0; index < count; index++) {
            if (keys[index].equals(key)) {
                return index;
            }
        }

        return -1;
    }

    private void resize() {
        int newSize = keys.length * 2;
        if (newSize == 0) {
            newSize = 1;
        }

        String[] newKeys = new String[newSize];
        int[] newValues = new int[newSize];
        for (int index = 0; index < count; index++) {
            newKeys[index] = keys[index];
            newValues[index] = values[index];
        }

        keys = newKeys;
        values = newValues;
    }
}
