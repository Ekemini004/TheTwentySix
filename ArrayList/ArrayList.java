
public class ArrayList {

    String[] element = new String[5];
    int numberOfElements = 0;

    public void add(String value) {

        if (numberOfElements == element.length) {

            String[] newArray = new String[element.length * 2];

            for (int index = 0; index < numberOfElements; index++) {
                newArray[index] = element[index];
            }

            element = newArray;

        }

        element[numberOfElements] = value;
        numberOfElements++;

    }

    public String get(int index) {

        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException();
        }

        return element[index];

    }

    public void set(int index, String value) {

        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException();
        }

        element[index] = value;

    }

    public String remove(int index) {

        if (index < 0 || index >= numberOfElements) {
            throw new IndexOutOfBoundsException();
        }

        String removedElement = element[index];

        for (int nextIndex = index; nextIndex < numberOfElements - 1; nextIndex++) {
            element[nextIndex] = element[nextIndex + 1];
        }

        numberOfElements--;

        return removedElement;

    }

    public int size() {
        return numberOfElements;
    }

    public boolean isEmpty() {

        if (numberOfElements != 0)
            return false;
        else
            return true;

    }

}

