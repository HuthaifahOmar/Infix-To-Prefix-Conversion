package com.example.demo2;

public class CursorArray<T extends Comparable<T>> {
    private int size = 10;
    Node<T>[] arr;

    public CursorArray(int var1) {
        this.size = var1;
        this.arr = new Node[var1];
        this.initialization();
    }

    public CursorArray() {
        this.arr = new Node[this.size];
        this.initialization();
    }

    private void initialization() {
        for(int var1 = 0; var1 < this.arr.length - 1; ++var1) {
            this.arr[var1] = new Node((Comparable)null, var1 + 1);
        }

        this.arr[this.arr.length - 1] = new Node((Comparable)null, 0);
    }

    public int malloc() {
        int var1 = this.arr[0].getNext();
        this.arr[0].setNext(this.arr[var1].getNext());
        return var1;
    }

    public void free(int var1) {
        this.arr[var1] = new Node((Comparable)null, this.arr[0].getNext());
        this.arr[0].setNext(var1);
    }

    public boolean isNull(int var1) {
        return this.arr[var1] == null;
    }

    public boolean isEmpty(int var1) {
        return this.arr[var1].getNext() == 0;
    }

    public boolean isLast(int var1) {
        return this.arr[var1].getNext() == 0;
    }

    public int createList() {
        int var1 = this.malloc();
        if (var1 != 0) {
            this.arr[var1].setNext(0);
        } else {
            var1 = -1;
        }

        return var1;
    }

    public void insertFirst(T var1, int var2) throws IndexOutOfBoundsException {
        if (!this.isNull(var2)) {
            int var3 = this.malloc();
            if (var3 != 0) {
                this.arr[var3] = new Node(var1, this.arr[var2].getNext());
                this.arr[var2].setNext(var3);
            } else {
                throw new IndexOutOfBoundsException("cursor array is Full");
            }
        }
    }

    public T deleteFirst(int var1) {
        if (!this.isNull(var1) && !this.isEmpty(var1)) {
            int var2 = this.arr[var1].getNext();
            Node var3 = this.arr[var2];
            this.arr[var1].setNext(var3.getNext());
            this.free(var2);
            return (T)var3.getData();
        } else {
            return null;
        }
    }

    public T returnFirst(int var1) {
        int var2 = this.arr[var1].getNext();
        Node var3 = this.arr[var2];
        return (T)var3.getData();
    }

    public int getSize() {
        return this.size;
    }

    public void clear(int var1) {
        while(!this.isEmpty(var1)) {
            this.deleteFirst(var1);
        }

    }
}

