package Datastructures;

import Interfaces.MySearchTree;

public class BinarySearchTree<E extends Comparable<E>> implements MySearchTree<E> {

    private static class Node<E> {
        E element;
        Node<E> parent;
        Node<E> left;
        Node<E> right;

        public Node(E data) {
            this.element = data;
            this.parent = null;
            this.left = null;
            this.right = null;
        }
    }

    private Node<E> root;
    private int size;

    public BinarySearchTree() {
        root = null;
        size = 0;
    }


    @Override
    public boolean add(E element) {
        if (isEmpty()) {
            root = new Node<>(element);
            size++;
            return true;
        }

        Node<E> node = findNode(root, element);

        if (element.compareTo(node.element) < 0) {
            node.left = new Node<>(element);
            node.left.parent = node;
            size++;

        } else if (element.compareTo(node.element) > 0) {
            node.right = new Node<>(element);
            node.right.parent = node;
            size++;

        } else return false;

        return true;
    }

    @Override
    public boolean remove(E element) {
        Node<E> node = findNode(root, element);

        if (!node.element.equals(element)) return false;

        if (node.left == null && node.right == null) {
            updateReferenceOfParent(node, null);

        } else if (node.left == null) {
            updateReferenceOfParent(node, node.right);
            node.right.parent = node.parent;

        } else if (node.right == null) {
            updateReferenceOfParent(node, node.left);
            node.left.parent = node.parent;

        } else {
            Node<E> minOfRight = findMin(node.right);

            if (minOfRight.right == null) {
                minOfRight.parent.left = null;
            } else {
                minOfRight.right.parent = minOfRight.parent;
                minOfRight.parent.left = minOfRight.right;
            }

            updateReferenceOfParent(node, minOfRight);
            minOfRight.parent = node.parent;
            minOfRight.left = node.left;
            minOfRight.right = node.right;
        }

        size--;
        return true;
    }

    @Override
    public boolean contains(E element) {
        return findNode(root, element).element.equals(element);
    }

    @Override
    public E findMin() {
        return findMin(root).element;
    }

    @Override
    public E findMax() {
        return findMax(root).element;
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    //////////////////////////////////////////////////////////////////////////////
    //////////////////////////////PRIVATE HELPERS/////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////

    private Node<E> findNode(Node<E> current, E element) {
        if (element.compareTo(current.element) < 0) {
            return current.left == null ? current : findNode(current.left, element);

        } else if (element.compareTo(current.element) > 0) {
            return current.right == null ? current : findNode(current.right, element);

        } else {
            return current;
        }
    }

    private Node<E> findMin(Node<E> node) {
        while (node.left != null) {
            node = node.left;
        }

        return node;
    }

    private Node<E> findMax(Node<E> node) {
        while (node.right != null) {
            node = node.right;
        }

        return node;
    }

    private void updateReferenceOfParent(Node<E> child, Node<E> newChild) {
        if (child.parent == null) {
            root = newChild;
            return;
        }

        if (child.element.compareTo(child.parent.element) < 0) {
            child.parent.left = newChild;
        } else {
            child.parent.right = newChild;
        }
    }
}
