package linkedList;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTest {

    @Test
    public void testListStartsEmpty() {
        LinkedList list = new LinkedList();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void testAddAtBothEnds() {
        LinkedList list = new LinkedList();
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        assertEquals(1, list.get(0));
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    public void testRemoveFirst() {
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        assertEquals(1, list.removeFirst());
        assertEquals(2, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    public void testRemoveLast() {
        LinkedList list = new LinkedList();
        list.addLast(1);
        list.addLast(2);
        assertEquals(2, list.removeLast());
        assertEquals(1, list.get(0));
        assertEquals(1, list.size());
    }

    @Test
    public void testRemovingLastValueMakesListEmpty() {
        LinkedList list = new LinkedList();
        list.addFirst(1);
        assertEquals(1, list.removeLast());
        assertTrue(list.isEmpty());
        list.addLast(2);
        assertEquals(2, list.get(0));
    }

    @Test
    public void testRemoveFromEmptyListThrowsException() {
        LinkedList list = new LinkedList();
        assertThrows(IllegalStateException.class, () -> list.removeFirst());
        assertThrows(IllegalStateException.class, () -> list.removeLast());
    }

    @Test
    public void testGetInvalidIndexThrowsException() {
        LinkedList list = new LinkedList();
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }
}
