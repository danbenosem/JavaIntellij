package arrayList;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ArrayListTest {

    @Test
    public void testAddAndGet() {
        ArrayList list = new ArrayList(2);

        list.addElement(10);

        list.addElement(20);

        assertEquals(10, list.getElement(0));

        assertEquals(20, list.getElement(1));
    }

    @Test
    public void testSet() {
        ArrayList list = new ArrayList(2);

    list.addElement(10);
        list.set(0, 50);

        assertEquals(50, list.getElement(0));
    }

    @Test
    public void testRemoveMethod() {
        ArrayList list = new ArrayList(3);

        list.addElement(10);

        list.addElement(20);

        list.addElement(30);

        list.remove(1);

        assertEquals(2, list.size());

        assertEquals(30, list.getElement(1));
    }

    @Test
    public void testIsEmpty() {
        ArrayList list = new ArrayList(2);

        assertTrue(list.isEmpty());

        list.addElement(5);

        assertFalse(list.isEmpty());
    }

    @Test
    public void testSize() {
        ArrayList list = new ArrayList(2);

        list.addElement(1);

        list.addElement(2);

        assertEquals(2, list.size());
    }

    @Test
    public void testResize() {
        ArrayList list = new ArrayList(2);

        list.addElement(1);

        list.addElement(2);

        list.addElement(3);

        assertEquals(3, list.size());

        assertEquals(3, list.getElement(2));
    }

    @Test
    public void testGetInvalidIndex() {
        ArrayList list = new ArrayList(2);

        assertThrows(RuntimeException.class, () -> list.getElement(0));
    }

    @Test
    public void testSetInvalidIndex() {
        ArrayList list = new ArrayList(2);

        assertThrows(RuntimeException.class, () -> list.set(0, 10));
    }

    @Test
    public void testRemoveInvalidIndex() {
        ArrayList list = new ArrayList(2);

        assertThrows(RuntimeException.class, () -> list.remove(0));
    }

    @Test
    public void testAddToListWithZeroCapacity() {
        ArrayList list = new ArrayList(0);

        list.addElement(12);

        assertEquals(1, list.size());
        assertEquals(12, list.getElement(0));
    }
}
