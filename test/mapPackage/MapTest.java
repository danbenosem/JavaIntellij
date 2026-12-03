package mapPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapTest {

    @Test
    public void testMapStartsEmpty() {
        Map map = new Map(2);
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }

    @Test
    public void testPutAndGetValue() {
        Map map = new Map(2);
        map.put("one", 1);
        assertEquals(1, map.get("one"));
        assertTrue(map.containsKey("one"));
    }

    @Test
    public void testPuttingSameKeyUpdatesValue() {
        Map map = new Map(1);
        map.put("one", 1);
        map.put("one", 2);
        assertEquals(2, map.get("one"));
        assertEquals(1, map.size());
    }

    @Test
    public void testMapGrowsWhenFull() {
        Map map = new Map(1);
        map.put("one", 1);
        map.put("two", 2);
        assertEquals(2, map.size());
        assertEquals(2, map.get("two"));
    }

    @Test
    public void testMapWithZeroCapacityCanGrow() {
        Map map = new Map(0);

        map.put("one", 1);

        assertEquals(1, map.get("one"));
    }

    @Test
    public void testRemoveKey() {
        Map map = new Map(2);
        map.put("one", 1);
        map.put("two", 2);
        assertTrue(map.remove("one"));
        assertFalse(map.containsKey("one"));
        assertEquals(2, map.get("two"));
        assertEquals(1, map.size());
        assertFalse(map.remove("missing"));
    }

    @Test
    public void testGetMissingKeyThrowsException() {
        Map map = new Map(1);
        assertThrows(IllegalArgumentException.class, () -> map.get("missing"));
    }
}
