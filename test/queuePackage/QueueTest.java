package queuePackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    private Queue queue;

    @BeforeEach
    public void setUp() {
        queue = new Queue(5);

    }

    @Test

    public void testThatQueueIsEmpty() {

        assertTrue(queue.isEmpty());
    }

    @Test
    public void testThatQueueIsFull() {

        assertFalse(queue.isFull());
    }

    @Test
    public void testThatYouCanAddElements_in_the_queue() {

        queue.push(1);
        assertEquals(1, queue.getCurrentPointer());


    }

    @Test
    public void testThatYouCan_Remove_Elements_in_the_Queue() {

        queue.push(1);
        queue.push(1);

        assertEquals(2, queue.getCurrentPointer());
        queue.remove();

        assertEquals(1, queue.getCurrentPointer());

    }

    @Test
    public void testQueueKeepsFirstInFirstOutOrder() {
        queue.push(10);
        queue.push(20);

        assertEquals(10, queue.remove());
        assertEquals(20, queue.remove());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testQueueRejectsAddingWhenFull() {
        queue.push(1);
        queue.push(2);
        queue.push(3);
        queue.push(4);
        queue.push(5);

        assertTrue(queue.isFull());
        assertThrows(IllegalStateException.class, () -> queue.push(6));
    }

    @Test
    public void testRemoveFromEmptyQueueThrowsException() {
        assertThrows(IllegalStateException.class, () -> queue.remove());
    }

    @Test
    public void testPeekDoesNotRemoveElement() {
        queue.push(7);

        assertEquals(7, queue.peek());
        assertEquals(1, queue.getCurrentPointer());
    }
}
