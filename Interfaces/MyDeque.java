package Interfaces;

/**
 * This interface represents a double-ended queue (deque).
 *
 * @param <T> the type of elements in this deque
 */
public interface MyDeque<T> {

    /**
     * Inserts the specified element at the front of this deque.
     *
     * @param element the element to be added
     */
    void addFirst(T element);

    /**
     * Inserts the specified element at the end of this deque.
     *
     * @param element the element to be added
     */
    void addLast(T element);

    /**
     * Retrieves and removes the first element of this deque.
     *
     * @return the head of this deque, or {@code null} if this deque is empty
     */
    T removeFirst();

    /**
     * Retrieves and removes the last element of this deque.
     *
     * @return the tail of this deque, or {@code null} if this deque is empty
     */
    T removeLast();

    /**
     * Returns the number of elements in this deque.
     *
     * @return the number of elements in this deque
     */
    int size();

    /**
     * Returns {@code true} if this deque contains no elements.
     *
     * @return {@code true} if this deque contains no elements
     */
    boolean isEmpty();

    /**
     * Removes all of the elements from this deque. The deque will be empty after this call returns.
     */
    void clear();

    /**
     * Returns {@code true} if this deque contains the specified element.
     *
     * @param element element whose presence in this deque is to be tested
     * @return {@code true} if this deque contains the specified element
     */
    boolean contains(T element);

    /**
     * Retrieves, but does not remove, the first element of this deque, or returns {@code null} if this deque is empty.
     *
     * @return the first element of this deque, or {@code null} if this deque is empty
     */
    T peekFirst();

    /**
     * Retrieves, but does not remove, the last element of this deque, or returns {@code null} if this deque is empty.
     *
     * @return the last element of this deque, or {@code null} if this deque is empty
     */
    T peekLast();
}

