package Datastructures;

import Interfaces.MyDeque;
import Interfaces.MyList;

public class MyLinkedList<T> implements MyList<T>, MyDeque<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }


    @Override
    public void addFirst(T element) {
        Node<T> newNode = new Node<>(element);

        if (size == 0) {
            head = tail = newNode;

        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }

        size++;
    }

    @Override
    public void addLast(T element) {
        Node<T> newNode = new Node<>(element);

        if (size == 0) {
            head = tail = newNode;

        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) return null;

        T data = head.data;
        if (size == 1) {
            head = tail = null;

        } else {
            head.next.prev = null;
            head = head.next;
        }

        size--;

        return data;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) return null;

        T data = tail.data;
        if (size == 1) {
            head = tail = null;

        } else {
            tail.prev.next = null;
            tail = tail.prev;
        }

        size--;

        return data;
    }

    @Override
    public T peekFirst() {
        return head == null ? null : head.data;
    }

    @Override
    public T peekLast() {
        return tail == null ? null : tail.data;
    }

    @Override
    public void add(T element) {
        addLast(element);
    }

    @Override
    public void add(int index, T element) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();

        if (index == 0) {
            addFirst(element);

        } else if (index == size) {
            addLast(element);

        } else {
            Node<T> current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }

            Node<T> newNode = new Node<>(element);
            newNode.next = current.next;
            current.next = newNode;
            newNode.prev = current;
            newNode.next.prev = newNode;

            size++;
        }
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

        if (index == 0) {
            return removeFirst();

        } else if (index == size - 1) {
            return removeLast();

        } else {
            Node<T> current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            current.prev.next = current.next;
            current.next.prev = current.prev;

            size--;
            return current.data;
        }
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
        for (int i = 0; i < size; i++) {
            if (current.data.equals(element)) return true;
            current = current.next;
        }

        return false;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public int indexOf(T element) {
        Node<T> current = head;

        int index = 0;
        while (current != null) {
            if (current.data.equals(element)) return index;

            index++;
            current = current.next;
        }

        return -1;
    }

    @Override
    public int lastIndexOf(T element) {
        Node<T> current = tail;

        int index = size - 1;
        while (current != null) {
            if (current.data.equals(element)) return index;

            index--;
            current = current.prev;
        }

        return -1;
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
