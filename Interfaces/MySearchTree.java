package Interfaces;

/**
 * This interface represents a simple Binary Search Tree (BST) data structure.
 *
 * @param <E> the type of elements maintained by this tree
 */
public interface MySearchTree<E extends Comparable<E>> {

    /**
     * Inserts the specified element into the tree.
     *
     * @param element the element to be added to the tree
     * @return true if the element was successfully added, false if the element already exists
     */
    boolean add(E element);

    /**
     * Removes the specified element from the tree.
     *
     * @param element the element to be removed from the tree
     * @return true if the element was successfully removed, false if the element does not exist
     */
    boolean remove(E element);

    /**
     * Checks if the tree contains the specified element.
     *
     * @param element the element whose presence in the tree is to be tested
     * @return true if the tree contains the specified element, false otherwise
     */
    boolean contains(E element);

    /**
     * Returns the minimum element in the tree.
     *
     * @return the minimum element, or null if the tree is empty
     */
    E findMin();

    /**
     * Returns the maximum element in the tree.
     *
     * @return the maximum element, or null if the tree is empty
     */
    E findMax();

    /**
     * Removes all of the elements from this tree.
     * The tree will be empty after this call returns.
     */
    void clear();

    /**
     * Returns the number of elements in this tree (its size).
     *
     * @return the number of elements in this tree
     */
    int size();

    /**
     * Returns true if this tree contains no elements.
     *
     * @return true if this tree contains no elements
     */
    boolean isEmpty();
}
