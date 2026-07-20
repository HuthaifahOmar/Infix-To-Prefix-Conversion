package com.example.demo2;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MyDoubleLinkedList<T extends Comparable<T>> {

    MyDNode<T> head;
    MyDNode<T> dummy = new MyDNode<T>(null);

    public MyDoubleLinkedList() {
        dummy.setNext(dummy);
        dummy.setPrev(dummy);
        head = dummy;
    }

    public MyDNode<T> getHead() {
        return head;
    }

    public void setHead(MyDNode<T> head) {
        this.head = head;
    }

    public MyDNode<T> getDummy() {
        return dummy;
    }

    public void setDummy(MyDNode<T> dummy) {
        this.dummy = dummy;
    }

    public void addFirst(T data) {
        MyDNode<T> newnode = new MyDNode<T>(data);
        newnode.setNext(dummy.getNext());
        newnode.setPrev(dummy);
        dummy.getNext().setPrev(newnode);
        dummy.setNext(newnode);
    }

    public void addLast(T data) {
        MyDNode<T> newnode = new MyDNode<T>(data);
        newnode.setPrev(dummy.getPrev());
        newnode.setNext(dummy);
        dummy.getPrev().setNext(newnode);
        dummy.setPrev(newnode);
    }

    public void addSortedAscending(T data) {
        MyDNode<T> curr = head.getNext();
        MyDNode<T> newnode = new MyDNode<T>(data);

        if (curr == dummy) {
            newnode.setNext(dummy);
            newnode.setPrev(dummy);
            dummy.setNext(newnode);
            dummy.setPrev(newnode);
            return;
        }

        while (curr != dummy && curr.getData().compareTo(data) <= 0) {
            curr = curr.getNext();
        }

        newnode.setNext(curr);
        newnode.setPrev(curr.getPrev());
        curr.getPrev().setNext(newnode);
        curr.setPrev(newnode);
    }

    public void addUsersorted(T data) {
        addSortedAscending(data);
    }

    public void addSortedDescending(T data) {
        MyDNode<T> curr = head.getNext();
        MyDNode<T> newnode = new MyDNode<T>(data);

        if (curr == dummy) {
            newnode.setNext(dummy);
            newnode.setPrev(dummy);
            dummy.setNext(newnode);
            dummy.setPrev(newnode);
            return;
        }

        while (curr != dummy && curr.getData().compareTo(data) >= 0) {
            curr = curr.getNext();
        }

        newnode.setNext(curr);
        newnode.setPrev(curr.getPrev());
        curr.getPrev().setNext(newnode);
        curr.setPrev(newnode);
    }

    public boolean delete(T data) {
        if (data == null) {
            return false;
        }
        MyDNode<T> curr = head.getNext();
        while (curr != dummy) {
            if (curr.getData().compareTo(data) == 0) {
                curr.getPrev().setNext(curr.getNext());
                curr.getNext().setPrev(curr.getPrev());
                return true;
            }
            curr = curr.getNext();
        }
        return false;
    }

    public boolean search(T data) {
        if (data == null) {
            return false;
        }
        MyDNode<T> curr = head.getNext();
        while (curr != dummy) {
            if (curr.getData().compareTo(data) == 0) {
                return true;
            }
            curr = curr.getNext();
        }
        return false;
    }

    public boolean exists(T data) {
        return search(data);
    }

    public int length() {
        int size = 0;
        MyDNode<T> curr = dummy.getNext();
        while (curr != dummy) {
            size++;
            curr = curr.getNext();
        }
        return size;
    }

    public void clear() {
        dummy.setNext(dummy);
        dummy.setPrev(dummy);
    }

    public ObservableList<T> tolist() {
        ObservableList<T> list = FXCollections.observableArrayList();
        MyDNode<T> curr = head.getNext();
        while (curr != dummy) {
            list.add(curr.getData());
            curr = curr.getNext();
        }
        return list;
    }

    public boolean removeDuplicate() {
        if (head.getNext() == dummy) {
            return false;
        }
        MyDNode<T> curr1 = head.getNext();
        while (curr1 != dummy) {
            MyDNode<T> curr2 = curr1.getNext();
            while (curr2 != dummy) {
                MyDNode<T> nextNode = curr2.getNext();
                if (curr1.getData() != null && curr2.getData() != null
                        && curr1.getData().compareTo(curr2.getData()) == 0) {
                    curr2.getPrev().setNext(curr2.getNext());
                    curr2.getNext().setPrev(curr2.getPrev());
                }
                curr2 = nextNode;
            }
            curr1 = curr1.getNext();
        }
        return true;
    }

    public boolean RemoveDuplicate() {
        return removeDuplicate();
    }
}
