package com.example.demo2;


public interface StackInterface<T> {
    void push(T var1);

    T pop();

    T peek();

    boolean isEmpty();

    void clear();
}
