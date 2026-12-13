
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class QueueTest {

    @Test
    public void testThat_WhenQueueIsCreated_ItIsEmpty() {

        Queue queue = new Queue();

        Assertions.assertTrue(queue.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsEnqueued_QueueIsNotEmpty() {

        Queue queue = new Queue();

        queue.enqueue(10);

        Assertions.assertFalse(queue.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsEnqueued_PeekReturnsThatElement() {

        Queue queue = new Queue();

        queue.enqueue(10);

        Assertions.assertEquals(10, queue.peek());

    }

    @Test
    public void testThat_WhenMultipleElementsAreEnqueued_PeekReturnsTheFirstElement() {

        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        Assertions.assertEquals(10, queue.peek());

    }

    @Test
    public void testThat_WhenAnElementIsDequeued_TheFirstElementIsReturned() {

        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        int removedElement = queue.dequeue();

        Assertions.assertEquals(10, removedElement);

    }

    @Test
    public void testThat_WhenAnElementIsDequeued_TheNextElementBecomesTheFirstElement() {

        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.dequeue();

        Assertions.assertEquals(20, queue.peek());

    }

    @Test
    public void testThat_WhenAllElementsAreDequeued_QueueBecomesEmpty() {

        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();
        queue.dequeue();

        Assertions.assertTrue(queue.isEmpty());

    }

}

