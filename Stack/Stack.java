
public class Stack {

    int[] element = new int[5];
    int numberOfElements = 0;

    public void push(int value) {
        element[numberOfElements] = value;
        numberOfElements++;
    }

    public boolean isEmpty() {
        if (numberOfElements != 0)
            return false;
        else
            return true;
    }

    public int peek() {
        return element[numberOfElements - 1];
    }

    public int pop() {
        int value = element[numberOfElements - 1];
        numberOfElements--;
        return value;
    }

}

