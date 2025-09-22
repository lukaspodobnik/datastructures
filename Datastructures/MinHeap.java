package Datastructures;

import Interfaces.MyHeap;

import java.util.Arrays;

public class MinHeap<T extends Comparable<T>> implements MyHeap<T> {

    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2;

    private T[] heap;
    private int size;

    public MinHeap() {
        heap = (T[]) new Comparable[DEFAULT_CAPACITY];
        size = 0;
    }


    @Override
    public void insert(T element) {
        if (size == heap.length) {
            Arrays.copyOf(heap, size * GROWTH_FACTOR);
        }

        heap[size] = element;
        size++;
        heapifyUp(size - 1);
    }

    @Override
    public T remove() {
        if (isEmpty()) return null;

        T root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return root;
    }

    @Override
    public T peek() {
        return isEmpty() ? null : heap[0];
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
        Arrays.fill(heap, 0, size, null);
        size = 0;
    }

    //////////////////////////////////////////////////////////////////////////////
    ////////////////////////////PRIVATE HELPERS///////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////

    private void heapifyUp(int index) {
        int parentIndex = (index - 1) / 2;

        while (index > 0 && heap[index].compareTo(heap[parentIndex]) < 0) {
            swap(index, parentIndex);

            index = parentIndex;
            parentIndex = (index - 1) / 2;
        }
    }

    private void heapifyDown(int index) {
        int leftChildIndex = index * 2 + 1;
        int rightChildIndex = index * 2 + 2;
        int smalestChildIndex = index;

        if (leftChildIndex < size && heap[leftChildIndex].compareTo(heap[smalestChildIndex]) < 0) {
            smalestChildIndex = leftChildIndex;
        }

        if (rightChildIndex < size && heap[rightChildIndex].compareTo(heap[smalestChildIndex]) < 0) {
            smalestChildIndex = rightChildIndex;
        }

        if (smalestChildIndex != index) {
            swap(index, smalestChildIndex);
            heapifyDown(smalestChildIndex);
        }

    }

    private void swap(int i, int j) {
        T tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}
