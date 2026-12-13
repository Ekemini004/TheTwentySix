
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class LinkedListTest {

    @Test
    public void testThat_WhenLinkedListIsCreated_ItIsEmpty() {

        LinkedList linkedList = new LinkedList();

        Assertions.assertTrue(linkedList.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_LinkedListIsNotEmpty() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");

        Assertions.assertFalse(linkedList.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_SizeIncreasesByOne() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");

        Assertions.assertEquals(1, linkedList.size());

    }

    @Test
    public void testThat_WhenMultipleElementsAreAdded_SizeReturnsTheCorrectNumberOfElements() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");
        linkedList.add("David");

        Assertions.assertEquals(3, linkedList.size());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_GetFirstReturnsThatElement() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");

        Assertions.assertEquals("John", linkedList.getFirst());

    }

    @Test
    public void testThat_WhenMultipleElementsAreAdded_GetReturnsTheCorrectElementAtAnIndex() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");
        linkedList.add("David");

        Assertions.assertEquals("Mary", linkedList.get(1));

    }

    @Test
    public void testThat_WhenAnElementIsAdded_ItIsPlacedAtTheEndOfTheList() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");

        Assertions.assertEquals("John", linkedList.get(0));
        Assertions.assertEquals("Mary", linkedList.get(1));

    }

    @Test
    public void testThat_WhenTheFirstElementIsRemoved_TheNextElementBecomesTheFirstElement() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");

        linkedList.removeFirst();

        Assertions.assertEquals("Mary", linkedList.getFirst());

    }

    @Test
    public void testThat_WhenTheFirstElementIsRemoved_SizeDecreasesByOne() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");

        linkedList.removeFirst();

        Assertions.assertEquals(1, linkedList.size());

    }

    @Test
    public void testThat_WhenAllElementsAreRemoved_LinkedListBecomesEmpty() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");
        linkedList.add("Mary");

        linkedList.removeFirst();
        linkedList.removeFirst();

        Assertions.assertTrue(linkedList.isEmpty());

    }

    @Test
    public void testThat_WhenGetIsCalledWithAnInvalidIndex_IndexOutOfBoundsExceptionIsThrown() {

        LinkedList linkedList = new LinkedList();

        linkedList.add("John");

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            linkedList.get(2);
        });

    }

    @Test
    public void testThat_WhenGetFirstIsCalledOnAnEmptyList_IllegalStateExceptionIsThrown() {

        LinkedList linkedList = new LinkedList();

        Assertions.assertThrows(IllegalStateException.class, () -> {
            linkedList.getFirst();
        });

    }

}

