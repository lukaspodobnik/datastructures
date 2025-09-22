package Datastructures;

import Interfaces.MyQueue;

public class LinkedQueue<T> implements MyQueue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public LinkedQueue() {
        head = null;
        tail = null;
        size = 0;
    }


    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);

        if (size == 0) {
            head = tail = newNode;

        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    @Override
    public T remove() {
        if (isEmpty()) return null;

        if (size == 1) tail = null;
        T data = head.data;
        head = head.next;
        size--;

        return data;
    }

    @Override
    public T peek() {
        return isEmpty() ? null : head.data;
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
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public boolean contains(T element) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(element)) return true;
            current = current.next;
        }

        return false;
    }
}
