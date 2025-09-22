package Datastructures;

import Interfaces.MySet;

import java.util.LinkedList;

public class MyHashSet<E> implements MySet<E> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = .75f;

    private LinkedList<E>[] table;
    private int size;

    public MyHashSet() {
        table = new LinkedList[DEFAULT_CAPACITY];
        size = 0;

    }

    @Override
    public boolean add(E element) {
        int index = hash(element);
        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }

        for (E e : table[index]) {
            if (e.equals(element)) {
                return false;
            }
        }

        table[index].add(element);
        size++;

        if (size > table.length * LOAD_FACTOR) {
            resize();
        }

        return true;
    }

    @Override
    public boolean remove(E element) {
        int index = hash(element);
        if (table[index] != null && table[index].remove(element)) {
            size--;
            return true;
        }

        return false;
    }

    @Override
    public boolean contains(E element) {
        int index = hash(element);
        return table[index].contains(element);
    }

    @Override
    public void clear() {
        table = new LinkedList[DEFAULT_CAPACITY];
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

    private int hash(E element) {
        return element == null ? 0 : element.hashCode() & (table.length - 1);
    }

    private void resize() {
        LinkedList<E>[] oldTable = table;
        table = new LinkedList[oldTable.length * 2];
        size = 0;

        for (LinkedList<E> bucket : oldTable) {
            if (bucket != null) {
                for (E element : bucket) {
                    add(element);
                }
            }
        }
    }
}
