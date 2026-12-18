package com.PaperManagementSystem;

import java.util.*;

public class StackQueue {

    // ARRAY STACK
    int[] stack = new int[100];
    int top = -1;

    public void pushUndo(int id) {

        if (top < stack.length - 1) {
            stack[++top] = id;
        }
    }

    public Integer popUndo() {

        if (top == -1)
            return null;

        return stack[top--];
    }

    // LINKED LIST STACK
    class Node {
        Paper data;
        Node next;

        Node(Paper data) {
            this.data = data;
        }
    }

    Node recentTop;

    public void pushRecent(Paper p) {

        Node newNode = new Node(p);
        newNode.next = recentTop;
        recentTop = newNode;
    }

    public void displayRecent() {

        if (recentTop == null) {
            System.out.println("No recently viewed papers!");
            return;
        }

        Node temp = recentTop;

        System.out.println("Recently Viewed Papers:");

        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    // NORMAL QUEUE
    Queue<Paper> waitingQueue = new LinkedList<>();

    public void addWaiting(Paper p) {
        waitingQueue.add(p);
        System.out.println("Paper added to waiting queue!");
    }

    public void processWaiting() {

        if (waitingQueue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        Paper p = waitingQueue.remove();

        System.out.println("Processing paper:");
        p.display();
    }

    // CIRCULAR QUEUE
    String[] circularQueue = new String[5];

    int front = 0;
    int rear = -1;
    int size = 0;

    public void addImport(String request) {

        if (size == circularQueue.length) {
            System.out.println("Circular Queue is full!");
            return;
        }

        rear = (rear + 1) % circularQueue.length;

        circularQueue[rear] = request;
        size++;

        System.out.println("Import request added!");
    }

    public void processImport() {

        if (size == 0) {
            System.out.println("Circular Queue is empty!");
            return;
        }

        System.out.println("Processed Request: "
                + circularQueue[front]);

        circularQueue[front] = null;

        front = (front + 1) % circularQueue.length;

        size--;
    }
}