package org.example;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    void addbook(int id, String name) {
        books.add(new Book(id, name));
        System.out.println("Book added successfully");
    }

    void viewbooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        for (Book b : books) {
            System.out.println(
                    "ID: " + b.id +
                            ", Name: " + b.name +
                            ", Issued: " + b.isIssued
            );
        }
    }

    void issuebook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    b.isIssued = true;
                    System.out.println("Book issued successfully");
                } else {
                    System.out.println("Book already issued");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }

    void returnbook(int id) {
        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    b.isIssued = false;
                    System.out.println("Book returned successfully");
                } else {
                    System.out.println("Book was not issued");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }
}
