package ru.itis.inf601.lab1_14;

public class MapImpl implements IMap {
    private Node first;
    private int size;

    @Override
    public void put(int key, String value) {
        Node current = first;
        Node last = null;
        while (current != null) {
            last = current;
            if (current.getPair().getKey() == key) {
                current.setPair(new EntryImpl(key,value));
                return;
            }
            current = current.getNext();
        }
        last.setNext(new Node(new EntryImpl(key,value)));
        size++;
    }

    public String get(int key) {
        return null;
    }
    public int size() {
        return 0;
    }
    public String remove(int key) {
        return null;
    }
    public int[] keys() {
        return null;
    }
    public String[] values() {
        return null;
    }
}
