package org.example;
import java.util.Scanner;
public class LibraryManagement {
    public static void main(String[] args) {
        Library library = new Library();
                Scanner sc = new Scanner(System.in);

                while (true) {
                    System.out.println("1. Add book");
                    System.out.println("2. View books");
                    System.out.println("3. Issue book");
                    System.out.println("4. Return book");
                    System.out.println("5. Exit");

                    System.out.print("Choose option: ");
                    int choice = sc.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter book ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter book name: ");
                            String name = sc.nextLine();
                            library.addbook(id, name);
                            break;

                        case 2:
                            library.viewbooks();
                            break;

                        case 3:
                            System.out.print("Enter book ID to issue: ");
                            library.issuebook(sc.nextInt());
                            break;

                        case 4:
                            System.out.print("Enter book ID to return: ");
                            library.returnbook(sc.nextInt());
                            break;

                        case 5:
                            System.out.println("Thank you!");
                            return;

                        default:
                            System.out.println("Invalid choice");
                    }
                }
            }
        }



