package com.PaperManagementSystem;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // ARRAY
    static Paper[] array = new Paper[100];
    static int count = 0;

    // ARRAYLIST
    static ArrayList<Paper> paperList = new ArrayList<>();

    // LINKED LISTS
    static SinglyLinkedList singly = new SinglyLinkedList();
    static DoublyLinkedList doubly = new DoublyLinkedList();

    // STACKS AND QUEUES
    static StackQueue sq = new StackQueue();

    // Read number
    static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(sc.nextLine());
    }

    // Search paper by ID
    static Paper findPaper(int id) {

        for (Paper p : paperList) {
            if (p.id == id)
                return p;
        }

        return null;
    }

    // ADD PAPER
    static void addPaper() {

        if (count == array.length) {
            System.out.println("Storage is full!");
            return;
        }

        int id = readInt("Enter Paper ID: ");

        if (findPaper(id) != null) {
            System.out.println("ID already exists!");
            return;
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        int year = readInt("Enter Year: ");

        Paper p = new Paper(id, title, author, year);

        array[count++] = p;
        paperList.add(p);
        singly.add(p);
        doubly.add(p);

        System.out.println("Paper added successfully!");
    }

    // DISPLAY PAPERS
    static void displayPapers() {

        if (paperList.isEmpty()) {
            System.out.println("No papers available!");
            return;
        }

        for (Paper p : paperList) {
            p.display();
        }
    }

    // UPDATE PAPER
    static void updatePaper() {

        int id = readInt("Enter Paper ID: ");

        Paper p = findPaper(id);

        if (p == null) {
            System.out.println("Paper not found!");
            return;
        }

        System.out.print("Enter New Title: ");
        p.title = sc.nextLine();

        System.out.print("Enter New Author: ");
        p.author = sc.nextLine();

        p.year = readInt("Enter New Year: ");

        System.out.println("Paper updated!");
    }

    // DELETE PAPER
    static void deletePaper() {

        int id = readInt("Enter Paper ID: ");

        Paper p = findPaper(id);

        if (p == null) {
            System.out.println("Paper not found!");
            return;
        }

        paperList.remove(p);

        for (int i = 0; i < count; i++) {

            if (array[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    array[j] = array[j + 1];
                }

                array[--count] = null;
                break;
            }
        }

        singly.remove(id);
        doubly.remove(id);

        System.out.println("Paper deleted!");
    }

    // SEARCH PAPER
    static void searchPaper() {

        int id = readInt("Enter Paper ID: ");

        Paper p = findPaper(id);

        sq.pushUndo(id);

        if (p != null) {
            System.out.println("Paper found!");
            p.display();
            sq.pushRecent(p);
        } else {
            System.out.println("Paper not found!");
        }
    }

    // UNDO SEARCH
    static void undoSearch() {

        Integer id = sq.popUndo();

        if (id == null) {
            System.out.println("Nothing to undo!");
        } else {
            System.out.println("Last search selection undone: " + id);
        }
    }

    // WAITING QUEUE
    static void addWaiting() {

        int id = readInt("Enter Paper ID: ");

        Paper p = findPaper(id);

        if (p == null) {
            System.out.println("Paper not found!");
            return;
        }

        sq.addWaiting(p);
    }

    // RECURSION
    static void recursiveDisplay(ArrayList<String> authors, int index) {

        if (index == authors.size())
            return;

        String author = authors.get(index);

        System.out.println("\nAuthor: " + author);
        singly.displayByAuthor(author);

        recursiveDisplay(authors, index + 1);
    }

    // GET UNIQUE AUTHORS
    static ArrayList<String> getAuthors() {

        ArrayList<String> authors = new ArrayList<>();

        for (Paper p : paperList) {
            if (!authors.contains(p.author)) {
                authors.add(p.author);
            }
        }

        return authors;
    }

    // ITERATIVE DISPLAY
    static void iterativeDisplay() {

        ArrayList<String> authors = getAuthors();

        for (String author : authors) {
            System.out.println("\nAuthor: " + author);
            singly.displayByAuthor(author);
        }
    }

    // COMPARE SEARCHING AND INSERTION
    static void compareStructures() {

        int id = readInt("Enter Paper ID: ");

        long start;

        start = System.nanoTime();

        boolean a = false;

        for (int i = 0; i < count; i++) {
            if (array[i].id == id) {
                a = true;
                break;
            }
        }

        long arrayTime = System.nanoTime() - start;

        start = System.nanoTime();

        boolean b = findPaper(id) != null;

        long listTime = System.nanoTime() - start;

        start = System.nanoTime();

        boolean c = singly.search(id);

        long linkedTime = System.nanoTime() - start;

        System.out.println("\nSEARCH COMPARISON");
        System.out.println("Array: " + arrayTime + " ns");
        System.out.println("ArrayList: " + listTime + " ns");
        System.out.println("Linked List: " + linkedTime + " ns");

        System.out.println("Found: " + a + ", " + b + ", " + c);

        System.out.println("\nINSERTION COMPARISON");

        Paper sample = new Paper(999999,
                "Sample", "Test", 2026);

        start = System.nanoTime();
        array[count] = sample;
        long t1 = System.nanoTime() - start;
        array[count] = null;

        start = System.nanoTime();
        paperList.add(sample);
        long t2 = System.nanoTime() - start;
        paperList.remove(sample);

        start = System.nanoTime();
        singly.add(sample);
        long t3 = System.nanoTime() - start;
        singly.remove(sample.id);

        System.out.println("Array: " + t1 + " ns");
        System.out.println("ArrayList: " + t2 + " ns");
        System.out.println("Linked List: " + t3 + " ns");
    }

    // MAIN MENU
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== PAPER MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Paper");
            System.out.println("2. Display Papers");
            System.out.println("3. Update Paper");
            System.out.println("4. Delete Paper");
            System.out.println("5. Search Paper");
            System.out.println("6. Undo Last Search");
            System.out.println("7. Recently Viewed Papers");
            System.out.println("8. Add to Waiting Queue");
            System.out.println("9. Process Waiting Queue");
            System.out.println("10. Add Import Request");
            System.out.println("11. Process Import Request");
            System.out.println("12. Browse Forward");
            System.out.println("13. Browse Backward");
            System.out.println("14. Recursive Author Display");
            System.out.println("15. Iterative Author Display");
            System.out.println("16. Compare Data Structures");
            System.out.println("0. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addPaper();
                    break;

                case 2:
                    displayPapers();
                    break;

                case 3:
                    updatePaper();
                    break;

                case 4:
                    deletePaper();
                    break;

                case 5:
                    searchPaper();
                    break;

                case 6:
                    undoSearch();
                    break;

                case 7:
                    sq.displayRecent();
                    break;

                case 8:
                    addWaiting();
                    break;

                case 9:
                    sq.processWaiting();
                    break;

                case 10:
                    System.out.print("Enter Import Request: ");
                    sq.addImport(sc.nextLine());
                    break;

                case 11:
                    sq.processImport();
                    break;

                case 12:
                    doubly.forward();
                    break;

                case 13:
                    doubly.backward();
                    break;

                case 14:
                    recursiveDisplay(getAuthors(), 0);
                    break;

                case 15:
                    iterativeDisplay();
                    break;

                case 16:
                    compareStructures();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}