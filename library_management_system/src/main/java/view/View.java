package view;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Scanner;

import dao.DaoImplementation;
import entity.Book;
import entity.Library;
import entity.Status;

public class View {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DaoImplementation dao = new DaoImplementation();
        boolean stop = true;

        while (stop) {
            System.out.println("\nWelcome to Library Management System");
            System.out.println("1. Add Library");
            System.out.println("2. Add Book to Library");
            System.out.println("3. Find Book by Book ID");
            System.out.println("4. Find Books by Library ID");
            System.out.println("5. Find Books by Author Name");
            System.out.println("6. Update Book or Library");
            System.out.println("7. Delete Book or Library");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // ---------------- ADD LIBRARY ----------------
                case 1:
                    try {
                        Library library = new Library();
                        library.setLibrary_id(dao.generateLibrary_id());

                        System.out.print("Enter library name: ");
                        library.setLibrary_name(scanner.nextLine());

                        System.out.print("Enter library email: ");
                        library.setEmail(scanner.next());

                        System.out.print("Enter library phone: ");
                        library.setPhone(scanner.nextLong());
                        scanner.nextLine();

                        System.out.print("Enter librarian name: ");
                        library.setLibrarian_name(scanner.nextLine());

                        System.out.print("Enter library location: ");
                        library.setLibrary_location(scanner.next());

                        if (dao.saveLibrary(library)) {
                            System.out.println("Library added successfully!");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                // ---------------- ADD BOOK ----------------
                case 2:
                    try {
                        System.out.print("How many books do you want to add? ");
                        int count = scanner.nextInt();

                        System.out.print("Enter Library ID to add book: ");
                        int library_id = scanner.nextInt();
                        scanner.nextLine();

                        if (!dao.isLibary_idPresent(library_id)) {
                            System.out.println("Library does not exist!");
                            break;
                        }

                        while (count-- > 0) {
                            Book book = new Book();
                            book.setBook_id(dao.generateBookId());

                            System.out.print("Enter book title: ");
                            book.setTitle(scanner.nextLine());

                            System.out.print("Enter book author: ");
                            book.setAuthor(scanner.nextLine());

                            System.out.print("Enter book price: ");
                            book.setPrice(scanner.nextDouble());
                            scanner.nextLine();

                            System.out.print("Enter published date (yyyy-mm-dd): ");
                            book.setPublished_date(LocalDate.parse(scanner.nextLine()));

                            System.out.print("Enter issue date (yyyy-mm-dd): ");
                            book.setIssue_date(LocalDate.parse(scanner.nextLine()));

                            System.out.println("Select status: 1.LOST 2.ISSUED 3.AVAILABLE");
                            int st = scanner.nextInt();
                            scanner.nextLine();

                            switch (st) {
                                case 1: book.setStatus(Status.LOST); break;
                                case 2: book.setStatus(Status.ISSUED); break;
                                case 3: book.setStatus(Status.AVILABLE); break;
                                default: book.setStatus(Status.AVILABLE);
                            }

                            book.setLibrary_id(library_id);

                            if (dao.addBook(book))
                                System.out.println("Book added successfully!");
                            else
                                System.out.println("Failed to add book.");
                        }

                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                // ---------------- FIND BOOK BY ID ----------------
                case 3:
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    LinkedList<Book> books = dao.getBookById(bookId);

                    if (books.isEmpty())
                        System.out.println("No book found.");
                    else
                        books.forEach(System.out::println);

                    break;

                // ---------------- FIND BOOKS BY LIBRARY ID ----------------
                case 4:
                    System.out.print("Enter Library ID: ");
                    int libId = scanner.nextInt();

                    LinkedList<Book> libBooks = dao.getBookByLibraryId(libId);

                    if (libBooks.isEmpty())
                        System.out.println("No books found.");
                    else
                        libBooks.forEach(System.out::println);

                    break;

                // ---------------- FIND BOOKS BY AUTHOR ----------------
                case 5:
                    System.out.print("Enter Author Name: ");
                    String authorName = scanner.nextLine();

                    LinkedList<Book> authorBooks = dao.getBookByAurthor(authorName);

                    if (authorBooks.isEmpty())
                        System.out.println("No books found.");
                    else
                        authorBooks.forEach(System.out::println);

                    break;

                // ---------------- UPDATE ----------------
                case 6:
                    System.out.println("Update: 1.Library 2.Book");
                    int up = scanner.nextInt();

                    if (up == 1) {
                        System.out.print("Enter Library ID: ");
                        int lid = scanner.nextInt();

                        if (dao.isLibary_idPresent(lid)) {
                            System.out.println("1.Name 2.Location 3.Email 4.Phone 5.Librarian");
                            int field = scanner.nextInt();

                            if (dao.updateLibraryTable(lid, field) > 0)
                                System.out.println("Library updated!");
                        } else {
                            System.out.println("Library not found.");
                        }

                    } else if (up == 2) {
                        System.out.print("Enter Book ID: ");
                        int bid = scanner.nextInt();

                        if (dao.isBookIdPresent(bid)) {
                            System.out.println("1.Title 2.Author 3.Price 4.Published 5.Issue 6.Status 7.Library ID");
                            int f = scanner.nextInt();
                            System.out.println("Enter title");
                            if (dao.updateBookTable(bid, f) > 0)
                                System.out.println("Book updated!");
                        } else {
                            System.out.println("Book not found.");
                        }
                    }
                    break;

                // ---------------- DELETE ----------------
                case 7:
                    System.out.println("Delete: 1.Library 2.Book");
                    int del = scanner.nextInt();

                    if (del == 1) {
                        System.out.print("Enter Library ID: ");
                        int lid = scanner.nextInt();

                        if (dao.isLibary_idPresent(lid)) {
                            dao.deleteLibraryById(lid);
                            System.out.println("Library deleted!");
                        } else {
                            System.out.println("Library not found.");
                        }

                    } else if (del == 2) {
                        System.out.print("Enter Book ID: ");
                        int bid = scanner.nextInt();

                        if (dao.isBookIdPresent(bid)) {
                            dao.deleteBookById(bid);
                            System.out.println("Book deleted.");
                        } else {
                            System.out.println("Book not found.");
                        }
                    }
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("Continue? (1=Yes, 0=No): ");
            stop = scanner.nextInt() == 1;
            scanner.nextLine();
        }

        scanner.close();
        System.out.println("Goodbye!");
    }
}
