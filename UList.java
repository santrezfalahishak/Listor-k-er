import java.util.Iterator;

public class UList<T> implements Iterable<T> {

    private T[] array;
    private int size;

    @SuppressWarnings("unchecked")
    public UList() {
        array = (T[]) new Object[10];
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public T get(int index) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return array[index];
    }

    public void set(int index, T obj) {
        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        array[index] = obj;
    }

    public boolean contains(T obj) {
        for(int i = 0; i < size; i++) {
            if(array[i].equals(obj)) {
                return true;
            }
        }
        return false;
    }

    public int indexOf(T obj) {
        for(int i = 0; i < size; i++) {
            if(array[i].equals(obj)) {
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        if(size == array.length) {
            T[] newArray = (T[]) new Object[array.length * 2];

            for(int i = 0; i < size; i++) {
                newArray[i] = array[i];
            }

            array = newArray;
        }
    }

    public boolean add(T obj) {

        if(contains(obj)) {
            return false;
        }

        resize();

        array[size++] = obj;
        return true;
    }

    public void add(int index, T obj) {
        if(index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        if(contains(obj)) {
            return; // avslutar metoden
        }

        resize();

        for(int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }

        array[index] = obj;
        size++;
    }

    public boolean remove(T obj) {
        for(int i = 0; i < size; i++) {

            if(array[i].equals(obj)) {

                for(int j = i + 1; j < size; j++) {
                    array[j - 1] = array[j];
                }

                array[size - 1] = null;
                size--;

                return true;
            }
        }
        return false;
    }

    public T remove(int index) {

        if(index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        T removed = array[index];

        for(int i = index + 1; i < size; i++) {
            array[i - 1] = array[i];
        }

        array[size - 1] = null;
        size--;

        return removed;
    }

    public void clear() {
        for(int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    @Override
    public String toString() {
        String result = "[";

        for(int i = 0; i < size; i++) {
            result += array[i];

            if(i < size - 1) {
                result += ", ";
            }
        }

        result += "]";
        return result;
    }

    // ===== ITERABLE =====

    @Override
    public Iterator<T> iterator() {
        return new UListIterator();
    }

    private class UListIterator implements Iterator<T> {

        private int currentIndex = 0;

        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }

        @Override
        public T next() {
            return array[currentIndex++];
        }
    }
}