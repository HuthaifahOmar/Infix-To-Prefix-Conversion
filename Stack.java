package com.example.demo2;
public class Stack<T extends Comparable<T>> implements StackInterface<T> {
    private CursorArray<T> cursor = new CursorArray<>(50);
    private int l;

    public Stack() {
        l = cursor.createList();
    }

    @Override
    public void push(T data) throws IndexOutOfBoundsException {
        cursor.insertFirst(data, l);
    }

    @Override
    public T pop() {
        return cursor.deleteFirst(l);
    }

    @Override
    public T peek() {
        return cursor.returnFirst(l);
    }

    @Override
    public boolean isEmpty() {
        return cursor.isEmpty(l);
    }

    @Override
    public void clear() {
        cursor = new CursorArray<>(l);

    }

}
