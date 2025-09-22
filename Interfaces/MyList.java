package Interfaces;

/**
 * This interface represents a custom list.
 *
 * @param <T> the type of elements in this list
 */
public interface MyList<T> {
    /**
     * Adds an element to the end of the list.
     *
     * @param element the element to be added
     */
    void add(T element);

    /**
     * Adds an element at the specified position in the list.
     *
     * @param index   the index at which the specified element is to be inserted
     * @param element the element to be added
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    void add(int index, T element);

    /**
     * Returns the element at the specified position in the list.
     *
     * @param index the index of the element to return
     * @return the element at the specified position in the list
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    T get(int index);

    /**
     * Removes the element at the specified position in the list.
     *
     * @param index the index of the element to be removed
     * @return the element previously at the specified position
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    T remove(int index);

    /**
     * Returns the number of elements in the list.
     *
     * @return the number of elements in the list
     */
    int size();

    /**
     * Returns true if the list contains no elements.
     *
     * @return true if the list contains no elements
     */
    boolean isEmpty();

    /**
     * Returns true if the list contains the specified element.
     *
     * @param element element whose presence in this list is to be tested
     * @return true if this list contains the specified element
     */
    boolean contains(T element);

    /**
     * Removes all of the elements from the list. The list will be empty after this call returns.
     */
    void clear();

    /**
     * Returns the index of the first occurrence of the specified element in the list,
     * or -1 if this list does not contain the element.
     *
     * @param element element to search for
     * @return the index of the first occurrence of the specified element in the list,
     * or -1 if this list does not contain the element
     */
    int indexOf(T element);

    /**
     * Returns the index of the last occurrence of the specified element in the list,
     * or -1 if this list does not contain the element.
     *
     * @param element element to search for
     * @return the index of the last occurrence of the specified element in the list,
     * or -1 if this list does not contain the element
     */
    int lastIndexOf(T element);

    /**
     * Returns an array containing all of the elements in the list in proper sequence.
     *
     * @return an array containing all of the elements in the list in proper sequence
     */
    T[] toArray();
}
