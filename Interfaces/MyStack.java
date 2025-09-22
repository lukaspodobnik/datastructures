package Interfaces;

/**
 * This interface represents a stack (LIFO).
 *
 * @param <T> the type of elements in this stack
 */
public interface MyStack<T> {

    /**
     * Pushes an element onto the top of the stack.
     *
     * @param element the element to be pushed onto the stack
     */
    void push(T element);

    /**
     * Removes and returns the element at the top of the stack.
     *
     * @return the element at the top of the stack, or {@code null} if the stack is empty
     */
    T pop();

    /**
     * Returns the element at the top of the stack without removing it.
     *
     * @return the element at the top of the stack, or {@code null} if the stack is empty
     */
    T peek();

    /**
     * Returns the number of elements in the stack.
     *
     * @return the number of elements in the stack
     */
    int size();

    /**
     * Returns {@code true} if the stack contains no elements.
     *
     * @return {@code true} if the stack contains no elements
     */
    boolean isEmpty();

    /**
     * Removes all of the elements from the stack.
     */
    void clear();
}
