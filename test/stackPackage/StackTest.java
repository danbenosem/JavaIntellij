package stackPackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    private Stack stack;

    @BeforeEach
    public void setUp() {
        stack = new Stack(3);
    }

    @Test
    public void testPush() {
        stack.push(10);

        stack.push(20);

        assertEquals(2, stack.size());

        assertEquals(20, stack.peek());
    }

    @Test
    public void testPop() {
        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.pop());

        assertEquals(1, stack.size());
        assertEquals(10, stack.peek());
    }

    @Test
    public void testPeek() {
        stack.push(100);

        assertEquals(100, stack.peek());

        assertEquals(1, stack.size());
    }

    @Test
    public void testIsEmpty() {
        assertTrue(stack.isEmpty());

        stack.push(10);

        assertFalse(stack.isEmpty());
    }

    @Test
    public void testIsFull() {
        assertFalse(stack.isFull());

        stack.push(10);
        stack.push(20);

        stack.push(30);

        assertTrue(stack.isFull());
    }

    @Test
    public void testSize() {
        assertEquals(0, stack.size());

        stack.push(10);

        stack.push(20);

        assertEquals(2, stack.size());

        stack.pop();

        assertEquals(1, stack.size());
    }

}
