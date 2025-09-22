package Datastructures;

import Interfaces.MyList;

public class SinglyLinkedList<T> implements MyList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }


    @Override
    public void add(T element) {
        if (head == null) {
            head = new Node<>(element);

        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node<>(element);
        }

        size++;
    }

    @Override
    public void add(int index, T element) {
        if (index > size || index < 0) throw new IndexOutOfBoundsException();

        Node<T> newNode = new Node<>(element);

        if (index == 0) {
            newNode.next = head;
            head = newNode;

        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }

            newNode.next = current.next;
            current.next = newNode;
        }

        size++;
    }

    @Override
    public T get(int index) {
        checkIndex(index);

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.data;
    }

    @Override
    public T remove(int index) {
        checkIndex(index);

        T data;
        if (index == 0) {
            data = head.data;
            head = head.next;

        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }

            data = current.next.data;
            current.next = current.next.next;
        }

        size--;
        return data;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T element) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(element)) {
                return true;

            } else {
                current = current.next;
            }
        }

        return false;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public int indexOf(T element) {
        int index = 0;
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(element)) {
                return index;

            } else {
                current = current.next;
                index++;
            }
        }

        return -1;
    }

    @Override
    public int lastIndexOf(T element) {
        int index = 0;
        int lastIndex = -1;

        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(element)) lastIndex = index;

            current = current.next;
            index++;
        }

        return lastIndex;
    }

    @Override
    public T[] toArray() {
        T[] array = (T[]) new Object[size];

        Node<T> current = head;
        for (int i = 0; i < size; i++) {
            array[i] = current.data;
            current = current.next;
        }

        return array;
    }

    /////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////PRIVATE HELPERS//////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }
}
