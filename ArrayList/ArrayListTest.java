
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class ArrayListTest {

    @Test
    public void testThat_WhenArrayListIsCreated_ItIsEmpty() {

        ArrayList arrayList = new ArrayList();

        Assertions.assertTrue(arrayList.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_ArrayListIsNotEmpty() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");

        Assertions.assertFalse(arrayList.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_SizeIncreasesByOne() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");

        Assertions.assertEquals(1, arrayList.size());

    }

    @Test
    public void testThat_WhenMultipleElementsAreAdded_SizeReturnsTheCorrectNumberOfElements() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");
        arrayList.add("David");

        Assertions.assertEquals(3, arrayList.size());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_GetReturnsTheElementAtThatIndex() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");
        arrayList.add("David");

        Assertions.assertEquals("Mary", arrayList.get(1));

    }

    @Test
    public void testThat_WhenAnElementIsAdded_ItIsPlacedAtTheEndOfTheList() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        Assertions.assertEquals("John", arrayList.get(0));
        Assertions.assertEquals("Mary", arrayList.get(1));

    }

    @Test
    public void testThat_WhenAnElementIsReplaced_SetChangesTheElementAtThatIndex() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        arrayList.set(1, "Peter");

        Assertions.assertEquals("Peter", arrayList.get(1));

    }

    @Test
    public void testThat_WhenAnElementIsReplaced_SizeRemainsUnchanged() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        arrayList.set(1, "Peter");

        Assertions.assertEquals(2, arrayList.size());

    }

    @Test
    public void testThat_WhenAnElementIsRemoved_TheElementIsReturned() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        String removedElement = arrayList.remove(0);

        Assertions.assertEquals("John", removedElement);

    }

    @Test
    public void testThat_WhenAnElementIsRemoved_TheRemainingElementsShiftToTheLeft() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");
        arrayList.add("David");

        arrayList.remove(0);

        Assertions.assertEquals("Mary", arrayList.get(0));
        Assertions.assertEquals("David", arrayList.get(1));

    }

    @Test
    public void testThat_WhenAnElementIsRemoved_SizeDecreasesByOne() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        arrayList.remove(0);

        Assertions.assertEquals(1, arrayList.size());

    }

    @Test
    public void testThat_WhenAllElementsAreRemoved_ArrayListBecomesEmpty() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");

        arrayList.remove(0);
        arrayList.remove(0);

        Assertions.assertTrue(arrayList.isEmpty());

    }

    @Test
    public void testThat_WhenMoreThanFiveElementsAreAdded_ArrayListIncreasesItsCapacity() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");
        arrayList.add("Mary");
        arrayList.add("David");
        arrayList.add("Peter");
        arrayList.add("James");
        arrayList.add("Paul");

        Assertions.assertEquals(6, arrayList.size());
        Assertions.assertEquals("Paul", arrayList.get(5));

    }

    @Test
    public void testThat_WhenGetIsCalledWithAnInvalidIndex_IndexOutOfBoundsExceptionIsThrown() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            arrayList.get(2);
        });

    }

    @Test
    public void testThat_WhenSetIsCalledWithAnInvalidIndex_IndexOutOfBoundsExceptionIsThrown() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            arrayList.set(2, "Mary");
        });

    }

    @Test
    public void testThat_WhenRemoveIsCalledWithAnInvalidIndex_IndexOutOfBoundsExceptionIsThrown() {

        ArrayList arrayList = new ArrayList();

        arrayList.add("John");

        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> {
            arrayList.remove(2);
        });

    }

}

