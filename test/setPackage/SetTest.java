package setPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetTest {

    @Test
    public void testSetStartsEmpty() {
        Set set = new Set(2);
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    @Test
    public void testAddAndFindValue() {
        Set set = new Set(2);
        assertTrue(set.add(5));
        assertTrue(set.contains(5));
        assertEquals(1, set.size());
    }

    @Test
    public void testDuplicateValuesAreNotAdded() {
        Set set = new Set(1);
        assertTrue(set.add(3));
        assertFalse(set.add(3));
        assertEquals(1, set.size());
    }

    @Test
    public void testSetGrowsWhenFull() {
        Set set = new Set(1);
        set.add(1);
        set.add(2);
        assertEquals(2, set.size());
        assertTrue(set.contains(2));
    }

    @Test
    public void testSetWithZeroCapacityCanGrow() {
        Set set = new Set(0);

        assertTrue(set.add(8));
        assertTrue(set.contains(8));
    }

    @Test
    public void testRemoveValue() {
        Set set = new Set(2);
        set.add(1);
        set.add(2);
        assertTrue(set.remove(1));
        assertFalse(set.contains(1));
        assertEquals(1, set.size());
        assertFalse(set.remove(4));
    }
}
