package com.PaperManagementSystem;

public class DoublyLinkedList {

    class Node {
        Paper data;
        Node next;
        Node prev;

        Node(Paper data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    // Insert paper
    public void add(Paper p) {

        Node newNode = new Node(p);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Delete paper
    public void remove(int id) {

        Node temp = head;

        while (temp != null && temp.data.id != id) {
            temp = temp.next;
        }

        if (temp == null)
            return;

        if (temp.prev != null)
            temp.prev.next = temp.next;
        else
            head = temp.next;

        if (temp.next != null)
            temp.next.prev = temp.prev;
        else
            tail = temp.prev;
    }

    // Browse forward
    public void forward() {

        Node temp = head;

        if (temp == null) {
            System.out.println("No papers available!");
            return;
        }

        System.out.println("Forward Browsing:");

        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    // Browse backward
    public void backward() {

        Node temp = tail;

        if (temp == null) {
            System.out.println("No papers available!");
            return;
        }

        System.out.println("Backward Browsing:");

        while (temp != null) {
            temp.data.display();
            temp = temp.prev;
        }
    }
}