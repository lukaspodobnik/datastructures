package Datastructures;

import Interfaces.MyStack;

public class LinkedStack<T> implements MyStack<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> top;
    private int size;

    public LinkedStack() {
        top = null;
        size = 0;
    }


    @Override
    public void push(T element) {
        Node<T> newNode = new Node<>(element);
        if (size != 0) {
            newNode.next = top;
        }
        top = newNode;

        size++;
    }

    @Override
    public T pop() {
        if (isEmpty()) return null;

        T data = top.data;
        top.next = top;
        size--;

        return data;
    }

    @Override
    public T peek() {
        return isEmpty() ? null : top.data;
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
        top = null;
        size = 0;
    }
}
