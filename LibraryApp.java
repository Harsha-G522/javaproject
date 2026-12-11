package com.example.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private final List<Book> books = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> listBooks();
                case "3" -> searchBooks();
                case "4" -> lendBook();
                case "5" -> returnBook();
                case "6" -> running = false;
                default -> System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n=== Library Manager ===");
        System.out.println("1. Add a book");
        System.out.println("2. View all books");
        System.out.println("3. Search for a book");
        System.out.println("4. Lend a book");
        System.out.println("5. Return a book");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private void addBook() {
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty.");
            return;
        }

        books.add(new Book(title, author));
        System.out.println("Book added successfully.");
    }

    private void listBooks() {
        if (books.isEmpty()) {
            System.out.println("The library has no books.");
            return;
        }

        System.out.println("\nBooks:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    private void searchBooks() {
        System.out.print("Enter title to search: ");
        String searchText = scanner.nextLine().trim().toLowerCase();

        if (searchText.isEmpty()) {
            System.out.println("Search text cannot be empty.");
            return;
        }

        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchText)) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    private void lendBook() {
        Book book = selectBook("Enter the number of the book to lend: ");
        if (book == null) {
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("That book is already lent out.");
            return;
        }

        book.lend();
        System.out.println("Book lent successfully.");
    }

    private void returnBook() {
        Book book = selectBook("Enter the number of the book to return: ");
        if (book == null) {
            return;
        }

        if (book.isAvailable()) {
            System.out.println("That book is already in the library.");
            return;
        }

        book.returnBook();
        System.out.println("Book returned successfully.");
    }

    private Book selectBook(String prompt) {
        listBooks();
        if (books.isEmpty()) {
            return null;
        }

        System.out.print(prompt);
        try {
            int number = Integer.parseInt(scanner.nextLine().trim());
            if (number >= 1 && number <= books.size()) {
                return books.get(number - 1);
            }
        } catch (NumberFormatException ignored) {
            // Invalid input is handled below.
        }

        System.out.println("Invalid book number.");
        return null;
    }
}
