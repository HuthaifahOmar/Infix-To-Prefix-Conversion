package com.example.demo2;
public class MyDNode<T extends Comparable<T>> {

    private T data;
    private MyDNode<T> next;
    private MyDNode<T> prev;

    public MyDNode(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public MyDNode<T> getNext() {
        return next;
    }

    public void setNext(MyDNode<T> next) {
        this.next = next;
    }

    public MyDNode<T> getPrev() {
        return prev;
    }

    public void setPrev(MyDNode<T> prev) {
        this.prev = prev;
    }

    @Override
    public String toString() {
        return "DNode [data=" + data + ", next=" + next + ", prev=" + prev + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof MyDNode) {
            MyDNode<T> newnode = (MyDNode<T>) obj;
            if (this.data == null && newnode.data == null) {
                return true;
            } else if (this.data != null) {
                return this.data.equals(newnode.data);
            }
        }
        return false;
    }
}