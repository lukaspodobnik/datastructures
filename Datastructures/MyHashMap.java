package Datastructures;

import Interfaces.MyMap;

import java.util.LinkedList;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static class MyEntry<K, V> {
        K key;
        V value;

        public MyEntry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int DEFAULT_CAPACITY = 16;
    private final float LAOD_FACTOR = .75f;

    private LinkedList<MyEntry<K, V>>[] table;
    private int size;

    public MyHashMap() {
        table = new LinkedList[DEFAULT_CAPACITY];
        size = 0;
    }


    @Override
    public V put(K key, V value) {
        int index = hash(key);
        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }

        for (MyEntry<K, V> entry : table[index]) {
            if (key.equals(entry.key)) {
                V oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }

        table[index].add(new MyEntry<>(key, value));
        size++;

        if (size > table.length * LAOD_FACTOR) {
            resize();
        }

        return null;
    }

    @Override
    public V get(K key) {
        int index = hash(key);

        if (table[index] == null) {
            return null;
        }

        for (MyEntry<K, V> entry : table[index]) {
            if (key.equals(entry.key)) {
                return entry.value;
            }
        }

        return null;
    }

    @Override
    public V remove(K key) {
        int index = hash(key);
        if (table[index] == null) {
            return null;
        }

        for (MyEntry<K, V> entry : table[index]) {
            if (key.equals(entry.key)) {
                V value = entry.value;
                table[index].remove(entry);
                size--;
                return value;
            }
        }

        return null;
    }

    @Override
    public boolean containsKey(K key) {
        return get(key) != null;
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

    private int hash(K key) {
        return key == null ? 0 : key.hashCode() & (table.length - 1);
    }

    private void resize() {
        LinkedList<MyEntry<K, V>>[] oldTable = table;
        table = new LinkedList[oldTable.length * 2];
        size = 0;

        for (LinkedList<MyEntry<K, V>> bucket : oldTable) {
            if (bucket != null) {
                for (MyEntry<K, V> entry : bucket) {
                    put(entry.key, entry.value);
                }
            }
        }
    }
}
