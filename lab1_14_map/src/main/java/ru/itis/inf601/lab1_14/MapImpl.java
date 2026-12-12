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

    @Override
    public String get (int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Операция невозможна, список пуст.");
        }
        Node current = first;
        while (current != null) {
            if (current.getPair().getKey() == key) {
                return current.getPair().getValue();
            }
            current = current.getNext();
        }
        throw new KeyNotFoundException("Ключ не найден.");
    }

    @Override
    public int size() {
        return size;
    }
    public String remove(int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Операция невозможна, список пуст.");
        }
        Node current = first;
        Node prev = null;
        if (first.getPair().getKey() == key) {
            String removed = current.getPair().getValue();
            first = current.getNext();
            return removed;
        }
        while (current != null) {

            if (current.getPair().getKey() == key) {
                String removed = current.getPair().getValue();
                prev.setNext(current.getNext());
                return removed;
            }
            prev = current;
            current = current.getNext();
        }
        throw new KeyNotFoundException("Ключ не найден.");
    }
    public int[] keys() {

        return null;
    }
    public String[] values() {
        return null;
    }
}
