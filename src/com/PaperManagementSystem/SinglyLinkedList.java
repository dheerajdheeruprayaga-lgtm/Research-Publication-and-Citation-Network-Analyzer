package com.PaperManagementSystem;

public class SinglyLinkedList {

    class Node {
        Paper data;
        Node next;

        Node(Paper data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    // Insert paper
    public void add(Paper p) {

        Node newNode = new Node(p);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Delete paper
    public void remove(int id) {

        if (head == null)
            return;

        if (head.data.id == id) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null &&
               temp.next.data.id != id) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // Search paper
    public boolean search(int id) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.id == id)
                return true;

            temp = temp.next;
        }

        return false;
    }

    // Display papers by author
    public void displayByAuthor(String author) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.author.equalsIgnoreCase(author)) {
                temp.data.display();
            }

            temp = temp.next;
        }
    }
}