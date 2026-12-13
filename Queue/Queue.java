
public class Queue {

    int[] element = new int[5];
    int numberOfElements = 0;

    public void enqueue(int value) {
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
        return element[0];
    }

    public int dequeue() {
        int value = element[0];

        for (int index = 0; index < numberOfElements - 1; index++) {
            element[index] = element[index + 1];
        }

        numberOfElements--;
        return value;
    }

}

