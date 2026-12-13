
public class Set {

    String[] element = new String[5];
    int numberOfElements = 0;

    public boolean add(String value) {

        for (int index = 0; index < numberOfElements; index++) {

            if (element[index].equals(value)) {
                return false;
            }

        }

        if (numberOfElements == element.length) {

            String[] newArray = new String[element.length * 2];

            for (int index = 0; index < numberOfElements; index++) {
                newArray[index] = element[index];
            }

            element = newArray;

        }

        element[numberOfElements] = value;
        numberOfElements++;

        return true;

    }

    public boolean contains(String value) {

        for (int index = 0; index < numberOfElements; index++) {

            if (element[index].equals(value)) {
                return true;
            }

        }

        return false;

    }

    public boolean remove(String value) {

        for (int index = 0; index < numberOfElements; index++) {

            if (element[index].equals(value)) {

                for (int nextIndex = index; nextIndex < numberOfElements - 1; nextIndex++) {
                    element[nextIndex] = element[nextIndex + 1];
                }

                numberOfElements--;

                return true;

            }

        }

        return false;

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

