
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class StackTest {

    @Test
    public void testThat_WhenStackIsCreated_ItIsEmpty() {

        Stack stack = new Stack();

        Assertions.assertTrue(stack.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsPushed_StackIsNotEmpty() {

        Stack stack = new Stack();

        stack.push(10);

        Assertions.assertFalse(stack.isEmpty());

    }

    @Test
    public void testThat_WhenAnElementIsPushed_PeekReturnsThatElement() {

        Stack stack = new Stack();

        stack.push(10);

        Assertions.assertEquals(10, stack.peek());

    }

    @Test
    public void testThat_WhenMultipleElementsArePushed_PeekReturnsTheLastElement() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(30, stack.peek());

    }

    @Test
    public void testThat_WhenAnElementIsPopped_TheLastElementIsReturned() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        int removedElement = stack.pop();

        Assertions.assertEquals(30, removedElement);

    }

    @Test
    public void testThat_WhenAnElementIsPopped_ThePreviousElementBecomesTheTopElement() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.pop();

        Assertions.assertEquals(20, stack.peek());

    }

    @Test
    public void testThat_WhenAllElementsArePopped_StackBecomesEmpty() {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        stack.pop();
        stack.pop();

        Assertions.assertTrue(stack.isEmpty());

    }

}

