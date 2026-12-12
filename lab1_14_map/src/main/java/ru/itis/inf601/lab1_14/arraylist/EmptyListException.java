package ru.itis.inf601.lab1_14.arraylist;

public class EmptyListException extends RuntimeException {
    public EmptyListException(String message) {
        super(message);
    }
    public EmptyListException() {
        super();
    }
}
