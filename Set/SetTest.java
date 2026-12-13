
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class SetTest {

    @Test
    public void testThat_WhenSetIsCreated_ItIsEmpty() {

        Set set = new Set();

        Assertions.assertTrue(set.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_SetIsNotEmpty() {

        Set set = new Set();

        set.add("John");

        Assertions.assertFalse(set.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_SizeIncreasesByOne() {

        Set set = new Set();

        set.add("John");

        Assertions.assertEquals(1, set.size());

    }

    @Test
    public void testThat_WhenMultipleElementsAreAdded_SizeReturnsTheCorrectNumberOfElements() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");
        set.add("David");

        Assertions.assertEquals(3, set.size());

    }

    @Test
    public void testThat_WhenAnExistingElementIsAdded_ItIsNotAddedAgain() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");

        boolean elementAdded = set.add("John");

        Assertions.assertFalse(elementAdded);
        Assertions.assertEquals(2, set.size());

    }

    @Test
    public void testThat_WhenAnElementIsAdded_ContainsReturnsTrueForThatElement() {

        Set set = new Set();

        set.add("John");

        Assertions.assertTrue(set.contains("John"));

    }

    @Test
    public void testThat_WhenAnElementDoesNotExist_ContainsReturnsFalse() {

        Set set = new Set();

        set.add("John");

        Assertions.assertFalse(set.contains("Mary"));

    }

    @Test
    public void testThat_WhenAnExistingElementIsRemoved_ItIsRemovedFromTheSet() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");

        boolean elementRemoved = set.remove("John");

        Assertions.assertTrue(elementRemoved);
        Assertions.assertFalse(set.contains("John"));

    }

    @Test
    public void testThat_WhenAnElementIsRemoved_SizeDecreasesByOne() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");

        set.remove("John");

        Assertions.assertEquals(1, set.size());

    }

    @Test
    public void testThat_WhenAnElementThatDoesNotExistIsRemoved_SetRemainsUnchanged() {

        Set set = new Set();

        set.add("John");

        boolean elementRemoved = set.remove("Mary");

        Assertions.assertFalse(elementRemoved);
        Assertions.assertEquals(1, set.size());

    }

    @Test
    public void testThat_WhenAllElementsAreRemoved_SetBecomesEmpty() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");

        set.remove("John");
        set.remove("Mary");

        Assertions.assertTrue(set.isEmpty());

    }

    @Test
    public void testThat_WhenMoreThanFiveElementsAreAdded_SetIncreasesItsCapacity() {

        Set set = new Set();

        set.add("John");
        set.add("Mary");
        set.add("David");
        set.add("Peter");
        set.add("James");
        set.add("Paul");

        Assertions.assertEquals(6, set.size());
        Assertions.assertTrue(set.contains("Paul"));

    }

}

