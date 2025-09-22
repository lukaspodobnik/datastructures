package Interfaces;

/**
 * This interface represents a heap (priority queue).
 *
 * @param <T> the type of elements in this heap
 */
public interface MyHeap<T extends Comparable<T>> {

    /**
     * Inserts the specified element into this heap.
     *
     * @param element the element to be added
     */
    void insert(T element);

    /**
     * Removes and returns the root element of this heap.
     *
     * @return the root element of this heap, or {@code null} if the heap is empty
     */
    T remove();

    /**
     * Returns the root element of this heap without removing it.
     *
     * @return the root element of this heap, or {@code null} if the heap is empty
     */
    T peek();

    /**
     * Returns the number of elements in this heap.
     *
     * @return the number of elements in this heap
     */
    int size();

    /**
     * Returns {@code true} if this heap contains no elements.
     *
     * @return {@code true} if this heap contains no elements
     */
    boolean isEmpty();

    /**
     * Removes all of the elements from this heap.
     */
    void clear();
}
