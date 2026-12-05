package ru.itis.inf601.lab1_13.linkedlist;


public class LinkedListImpl implements ILinkedList {

   private Node first;
   private int size;
   private Node last;

    @Override
    public int size() {
        return size;
    }

    @Override
    public int get(int position) {
        return 0;
    }

    @Override
    public void add(int value, int position) {

    }

    @Override
    public void delete(int position) {

    }

    @Override
    public int pop() {
        if (size == 0) {
            throw new EmptyListException("Операция невозможна, список пустой");
        }
        return 0;
    }

    @Override
    public void add(int value) {

    }

    // private Node last;

}
