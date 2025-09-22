package Interfaces;

/**
 * This interface represents a queue (FIFO).
 *
 * @param <T> the type of elements in this queue
 */
public interface MyQueue<T> {

  /**
   * Inserts the specified element into this queue.
   *
   * @param element the element to be added
   */
  void add(T element);

  /**
   * Retrieves and removes the head of this queue.
   *
   * @return the head of this queue, or {@code null} if this queue is empty
   */
  T remove();

  /**
   * Retrieves, but does not remove, the head of this queue.
   *
   * @return the head of this queue, or {@code null} if this queue is empty
   */
  T peek();

  /**
   * Returns the number of elements in this queue.
   *
   * @return the number of elements in this queue
   */
  int size();

  /**
   * Returns {@code true} if this queue contains no elements.
   *
   * @return {@code true} if this queue contains no elements
   */
  boolean isEmpty();

  /**
   * Removes all of the elements from this queue. The queue will be empty after this call returns.
   */
  void clear();

  /**
   * Returns {@code true} if this queue contains the specified element.
   *
   * @param element element whose presence in this queue is to be tested
   * @return {@code true} if this queue contains the specified element
   */
  boolean contains(T element);
}
