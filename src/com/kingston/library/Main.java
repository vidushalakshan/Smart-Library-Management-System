package com.kingston.library;

import com.kingston.library.model.*;
import com.kingston.library.pattern.builder.BookBuilder;
import com.kingston.library.pattern.command.*;
import com.kingston.library.pattern.strategy.*;
import com.kingston.library.service.LibraryService;
import com.kingston.library.util.DateUtil;
import java.util.*;

public class Main {
    private static LibraryService service;
    private static Scanner scanner;
    private static User currentUser;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        printHeader();
        service = new LibraryService();
        scanner = new Scanner(System.in);
        initializeData();
        showMainMenu();
    }

    private static void printHeader() {
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║   SMART LIBRARY MANAGEMENT SYSTEM                        ║");
        System.out.println("║   Kingston University - Programming III                  ║");
        System.out.println("║   Student ID: K2528827                                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void initializeData() {
        System.out.println("Initializing library system...\n");

        Book book1 = new BookBuilder()
                .setBasicInfo("B001", "Design Patterns", "Gang of Four", "Software Engineering", "978-0201633610")
                .setMetadata("1st Edition", Arrays.asList("patterns", "oop"))
                .build();

        Book book2 = new BookBuilder()
                .setBasicInfo("B002", "Clean Code", "Robert Martin", "Software Engineering", "978-0132350884")
                .setMetadata("1st Edition", Arrays.asList("clean-code", "practices"))
                .build();

        Book book3 = new BookBuilder()
                .setBasicInfo("B003", "Introduction to Algorithms", "Cormen", "Computer Science", "978-0262033848")
                .setMetadata("3rd Edition", Arrays.asList("algorithms", "data-structures"))
                .build();

        Book book4 = new BookBuilder()
                .setBasicInfo("B004", "The Pragmatic Programmer", "Hunt & Thomas", "Software Engineering", "978-0135957059")
                .setMetadata("2nd Edition", Arrays.asList("programming", "career"))
                .build();

        Book book5 = new BookBuilder()
                .setBasicInfo("B005", "Refactoring", "Martin Fowler", "Software Engineering", "978-0134757599")
                .setMetadata("2nd Edition", Arrays.asList("refactoring", "quality"))
                .build();

        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        service.addBook(book4);
        service.addBook(book5);

        User student = new User("U001", "Alice Johnson", "alice@university.edu", "0771234567", MembershipType.STUDENT);
        student.setFineStrategy(new StudentFineStrategy());
        student.setBorrowLimit(5);
        student.setLoanPeriod(14);

        User faculty = new User("U002", "Dr. Robert Brown", "robert@university.edu", "0777654321", MembershipType.FACULTY);
        faculty.setFineStrategy(new FacultyFineStrategy());
        faculty.setBorrowLimit(10);
        faculty.setLoanPeriod(30);

        User guest = new User("U003", "Emma Wilson", "emma@guest.com", "0779876543", MembershipType.GUEST);
        guest.setFineStrategy(new GuestFineStrategy());
        guest.setBorrowLimit(2);
        guest.setLoanPeriod(7);

        service.addUser(student);
        service.addUser(faculty);
        service.addUser(guest);

        System.out.println("✓ Loaded " + service.getAllBooks().size() + " books");
        System.out.println("✓ Registered " + service.getAllUsers().size() + " users");

    }

    private static void showMainMenu() {

        while (true) {
            System.out.println("\n═══════════════ MAIN MENU ═══════════════");
            System.out.println("1. Login as User");
            System.out.println("2. View All Books");
            System.out.println("3. Librarian Functions");
            System.out.println("4. View Reports");
            System.out.println("5. Design Patterns Info");
            System.out.println("0. Exit");
            System.out.println("════════════════════════════════════════");
            System.out.print("Select option: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    loginUser();
                    break;
                case 2:
                    viewAllBooks();
                    break;
                case 3:
                    librarianMenu();
                    break;
                case 4:
                    viewReports();
                    break;
                case 0:
                    System.out.println("\nThank you for using Smart Library Management System!");
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void loginUser() {
        System.out.println("\n─────────── USER LOGIN ───────────");
        List<User> users = service.getAllUsers();
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.printf("%d. %s (%s) - %s\n", i + 1, u.getName(), u.getId(), u.getMembershipType());
        }

        System.out.print("\nSelect user: ");
        int choice = input.nextInt();

        if (choice > 0 && choice <= users.size()) {
            currentUser = users.get(choice - 1);
            System.out.println("✓ Logged in as: " + currentUser.getName());
            userMenu();
        }
    }

    private static void userMenu() {
        while (currentUser != null) {
            System.out.println("\n═══════════════ USER MENU ═══════════════");
            System.out.println("User: " + currentUser.getName() + " (" + currentUser.getMembershipType() + ")");
            System.out.println("1. Browse Books");
            System.out.println("2. Borrow Book (COMMAND PATTERN)");
            System.out.println("3. Return Book (STRATEGY PATTERN)");
            System.out.println("4. Reserve Book");
            System.out.println("5. My Borrowed Books");
            System.out.println("6. My Notifications (OBSERVER PATTERN)");
            System.out.println("0. Logout");
            System.out.println("════════════════════════════════════════");
            System.out.print("Select option: ");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    browseBooks();
                    break;
                case 2:
                    borrowBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    reserveBook();
                    break;
                case 5:
                    viewMyBooks();
                    break;
                case 6:
                    viewMyNotifications();
                    break;
                case 0:
                    currentUser = null;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void browseBooks() {
        System.out.println("\n─────────── BOOK CATALOG ───────────");
        for (Book book : service.getAllBooks()) {
            System.out.println("\n " + book.getTitle());
            System.out.println("   ID: " + book.getId());
            System.out.println("   Author: " + book.getAuthor());
            System.out.println("   Category: " + book.getCategory());
            System.out.println("   Status: " + book.getStatus() + " (STATE PATTERN)");
            System.out.println("   Times borrowed: " + book.getBorrowHistory().size());
        }
    }

    private static void borrowBook() {
        System.out.println("\n─────────── BORROW BOOK (COMMAND PATTERN) ───────────");

        if (currentUser.getBorrowedBooks().size() >= currentUser.getBorrowLimit()) {
            System.out.println("Borrowing limit reached (" + currentUser.getBorrowLimit() + " books)");
            return;
        }

        List<Book> available = service.getAvailableBooks();
        if (available.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        for (int i = 0; i < available.size(); i++) {
            Book b = available.get(i);
            System.out.printf("%d. %s by %s\n", i + 1, b.getTitle(), b.getAuthor());
        }

        System.out.print("\nSelect book: ");
        int choice = input.nextInt();

        if (choice > 0 && choice <= available.size()) {
            Book book = available.get(choice - 1);
            Date dueDate = DateUtil.addDays(new Date(), currentUser.getLoanPeriod());

            Command cmd = new BorrowCommand(book, currentUser, dueDate);
            if (service.executeCommand(cmd)) {
                Transaction t = new Transaction("T" + System.currentTimeMillis(), "BORROW", book.getId(), currentUser.getId());
                t.setDueDate(dueDate);
                service.addTransaction(t);

                service.sendNotification(currentUser.getId(), "SUCCESS",
                        "Borrowed '" + book.getTitle() + "'. Due: " + dueDate);

                System.out.println("✓ Book borrowed successfully!");
                System.out.println("  Due date: " + dueDate);
                System.out.println("  Late fee: LKR " +
                        (currentUser.getMembershipType() == MembershipType.STUDENT ? "50" :
                                currentUser.getMembershipType() == MembershipType.FACULTY ? "20" : "100") + "/day");
            }
        }
    }

    private static void returnBook() {
        System.out.println("\n─────────── RETURN BOOK (STRATEGY PATTERN) ───────────");

        List<String> borrowed = currentUser.getBorrowedBooks();
        if (borrowed.isEmpty()) {
            System.out.println("No borrowed books");
            return;
        }

        List<Book> books = new ArrayList<>();
        for (int i = 0; i < borrowed.size(); i++) {
            Book b = service.getBookById(borrowed.get(i));
            if (b != null) {
                books.add(b);
                System.out.printf("%d. %s (Due: %s)\n", i + 1, b.getTitle(), b.getDueDate());
            }
        }

        System.out.print("\nSelect book: ");
        int choice = input.nextInt();

        if (choice > 0 && choice <= books.size()) {
            Book book = books.get(choice - 1);
            double fine = service.calculateFine(book, currentUser);

            Command cmd = new ReturnCommand(book, currentUser);
            if (service.executeCommand(cmd)) {
                Transaction t = new Transaction("T" + System.currentTimeMillis(), "RETURN", book.getId(), currentUser.getId());
                service.addTransaction(t);

                System.out.println("✓ Book returned successfully!");
                if (fine > 0) {
                    System.out.println("  Fine: LKR " + fine + " (STRATEGY PATTERN: " +
                            currentUser.getFineStrategy().getClass().getSimpleName() + ")");
                    service.sendNotification(currentUser.getId(), "WARNING",
                            "Overdue fine: LKR " + fine);
                } else {
                    System.out.println("  No fine - returned on time!");
                }
            }
        }
    }

    private static void reserveBook() {
        System.out.println("\n─────────── RESERVE BOOK ───────────");

        List<Book> borrowed = new ArrayList<>();
        for (Book b : service.getAllBooks()) {
            if (b.getStatus().equals("Borrowed")) {
                borrowed.add(b);
            }
        }

        if (borrowed.isEmpty()) {
            System.out.println("No books to reserve");
            return;
        }

        for (int i = 0; i < borrowed.size(); i++) {
            System.out.printf("%d. %s by %s\n", i + 1, borrowed.get(i).getTitle(), borrowed.get(i).getAuthor());
        }

        System.out.print("\nSelect book: ");
        int choice = input.nextInt();

        if (choice > 0 && choice <= borrowed.size()) {
            Book book = borrowed.get(choice - 1);
            Command cmd = new ReserveCommand(book, currentUser);
            if (service.executeCommand(cmd)) {
                System.out.println("✓ Book reserved successfully!");
                service.sendNotification(currentUser.getId(), "SUCCESS",
                        "Reserved '" + book.getTitle() + "'");
            }
        }
    }

    private static void viewMyBooks() {
        System.out.println("\n─────────── MY BORROWED BOOKS ───────────");
        List<String> borrowed = currentUser.getBorrowedBooks();

        if (borrowed.isEmpty()) {
            System.out.println("No borrowed books");
        } else {
            for (String bookId : borrowed) {
                Book b = service.getBookById(bookId);
                if (b != null) {
                    System.out.println("\n" + b.getTitle());
                    System.out.println("   Due: " + b.getDueDate());
                    double fine = service.calculateFine(b, currentUser);
                    if (fine > 0) {
                        System.out.println("Overdue fine: LKR " + fine);
                    }
                }
            }
            System.out.println("\nTotal: " + borrowed.size() + "/" + currentUser.getBorrowLimit());
        }
    }

    private static void viewMyNotifications() {
        System.out.println("\n─────────── NOTIFICATIONS (OBSERVER PATTERN) ───────────");
        List<Notification> notifs = service.getUserNotifications(currentUser.getId());

        if (notifs.isEmpty()) {
            System.out.println("No notifications");
        } else {
            for (Notification n : notifs) {
                String icon = n.getType().equals("SUCCESS") ? "✓" :
                        n.getType().equals("WARNING") ? "⚠" : "ℹ";
                System.out.println("\n" + icon + " [" + n.getType() + "] " + n.getTimestamp());
                System.out.println("  " + n.getMessage());
            }
        }
    }

    private static void viewAllBooks() {
        browseBooks();
    }

    private static void librarianMenu() {
        System.out.println("\n═══════════════ LIBRARIAN MENU ═══════════════");
        System.out.println("1. Add New Book (BUILDER PATTERN)");
        System.out.println("2. View All Users");
        System.out.println("3. View Transactions");
        System.out.println("4. Search Books");
        System.out.println("0. Back");
        System.out.println("═════════════════════════════════════════════");
        System.out.print("Select option: ");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                addBook();
                break;
            case 2:
                viewAllUsers();
                break;
            case 3:
                viewTransactions();
                break;
            case 4:
                searchBooks();
                break;
        }
    }

    private static void addBook() {
        System.out.println("\n─────────── ADD BOOK (BUILDER PATTERN) ───────────");
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Edition: ");
        String edition = scanner.nextLine();

        String id = "B" + String.format("%03d", service.getAllBooks().size() + 1);
        Book book = new BookBuilder()
                .setBasicInfo(id, title, author, category, isbn)
                .setMetadata(edition, new ArrayList<>())
                .build();

        service.addBook(book);
        System.out.println("✓ Book added: " + id);
    }

    private static void viewAllUsers() {
        System.out.println("\n─────────── ALL USERS ───────────");
        for (User u : service.getAllUsers()) {
            System.out.println("\n👤 " + u.getName());
            System.out.println("   ID: " + u.getId());
            System.out.println("   Type: " + u.getMembershipType());
            System.out.println("   Borrowed: " + u.getBorrowedBooks().size() + "/" + u.getBorrowLimit());
        }
    }

    private static void viewTransactions() {
        System.out.println("\n─────────── TRANSACTIONS ───────────");
        for (Transaction t : service.getAllTransactions()) {
            System.out.println("\n" + t.getType() + " - " + t.getId());
            System.out.println("  Book: " + t.getBookId());
            System.out.println("  User: " + t.getUserId());
            System.out.println("  Date: " + t.getDate());
        }
    }

    private static void searchBooks() {
        System.out.print("\nSearch term: ");
        String term = scanner.nextLine();
        List<Book> results = service.searchBooks(term);

        System.out.println("\nFound " + results.size() + " book(s):");
        for (Book b : results) {
            System.out.println("• " + b.getTitle() + " - " + b.getStatus());
        }
    }

    private static void viewReports() {
        System.out.println("\n═══════════════ REPORTS ═══════════════");
        System.out.println("1. Most Borrowed Books");
        System.out.println("2. Active Borrowers");
        System.out.println("3. Overdue Books (STRATEGY PATTERN)");
        System.out.println("4. Books by Category");
        System.out.println("0. Back");
        System.out.println("═══════════════════════════════════════");
        System.out.print("Select report: ");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                showMostBorrowed();
                break;
            case 2:
                showActiveBorrowers();
                break;
            case 3:
                showOverdueBooks();
                break;
            case 4:
                showBooksByCategory();
                break;
        }
    }

    private static void showMostBorrowed() {
        System.out.println("\n─────────── MOST BORROWED BOOKS ───────────");
        List<Book> top = service.getMostBorrowedBooks(5);
        for (int i = 0; i < top.size(); i++) {
            Book b = top.get(i);
            System.out.printf("%d. %s - %d times\n", i + 1, b.getTitle(), b.getBorrowHistory().size());
        }
    }

    private static void showActiveBorrowers() {
        System.out.println("\n─────────── ACTIVE BORROWERS ───────────");
        List<User> top = service.getActiveBorrowers(5);
        for (int i = 0; i < top.size(); i++) {
            User u = top.get(i);
            System.out.printf("%d. %s (%s) - %d borrows\n", i + 1, u.getName(),
                    u.getMembershipType(), u.getBorrowHistory().size());
        }
    }

    private static void showOverdueBooks() {
        System.out.println("\n─────────── OVERDUE BOOKS (STRATEGY PATTERN) ───────────");
        List<Transaction> overdue = service.getOverdueTransactions();

        if (overdue.isEmpty()) {
            System.out.println("✓ No overdue books!");
        } else {
            for (Transaction t : overdue) {
                Book b = service.getBookById(t.getBookId());
                User u = service.getUserById(t.getUserId());
                if (b != null && u != null) {
                    long days = DateUtil.getDaysBetween(t.getDueDate(), new Date());
                    double fine = u.getFineStrategy().calculateFine((int) days);
                    System.out.println("\n" + b.getTitle());
                    System.out.println("   User: " + u.getName());
                    System.out.println("   Days overdue: " + days);
                    System.out.println("   Fine: LKR " + fine + " (" +
                            u.getFineStrategy().getClass().getSimpleName() + ")");
                }
            }
        }
    }

    private static void showBooksByCategory() {
        System.out.println("\n─────────── BOOKS BY CATEGORY ───────────");
        Map<String, List<Book>> byCategory = service.getBooksByCategory();
        for (Map.Entry<String, List<Book>> entry : byCategory.entrySet()) {
            System.out.println("\n" + entry.getKey() + " (" + entry.getValue().size() + " books)");
            for (Book b : entry.getValue()) {
                System.out.println("   • " + b.getTitle());
            }
        }
    }
}