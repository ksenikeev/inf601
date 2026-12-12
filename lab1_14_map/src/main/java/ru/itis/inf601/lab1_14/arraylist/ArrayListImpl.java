package ru.itis.inf601.lab1_14.arraylist;

public class ArrayListImpl implements ILinkedList{
    int[] array = new int[10];
    int size = 0;

    public int size(){
        return size;
    }
    public int get(int position){
        if(position < 0 || position >= size){
            throw new IndexOutOfBoundsException();
        }
        return array[position];
    }
    public void add(int value, int position){
        if(position < 0 || position > size){
            throw new IndexOutOfBoundsException();
        }
        if (size == array.length) {
            int[] newArray = new int[size * 2];
            for (int i = 0; i < size; ++i) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        for (int i = size; i > position; --i) {
            array[i] = array[i - 1];
        }
        array[position] = value;

    } // добавление в указанную позицию
    public void delete(int position){
        if (position <0 || position> size-1) {
            throw new IndexOutOfBoundsException();
        }

        for (int i=position; i<size-1; i++) {
            array[i]=array[i+1];
        }
        size--;
    }

    public int pop(){
        if (size <= 0) {
            throw new EmptyListException();
        }
        int last = array[size - 1];
        size--;
        return last;

    } // вернуть последний элемент, и удалить его из списка
    public void add(int value){} // добавление в конец

    public void push(int value){

    }
}
