package com.kingston.library.service;

import com.kingston.library.model.*;
import com.kingston.library.pattern.command.Command;
import com.kingston.library.pattern.observer.*;
import com.kingston.library.util.DateUtil;
import java.util.*;
public class LibraryService {
    private List<Book> books;
    private List<User> users;
    private List<Transaction> transactions;
    private List<Notification> notifications;
    private List<String> commandLog;
    private Subject notificationSubject;
    private Map<String, UserObserver> userObservers;

    public LibraryService() {
        this.books = new ArrayList<>();
        this.users = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.notifications = new ArrayList<>();
        this.commandLog = new ArrayList<>();
        this.notificationSubject = new Subject();
        this.userObservers = new HashMap<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public Book getBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.getStatus().equals("Available")) {
                available.add(book);
            }
        }
        return available;
    }

    public List<Book> searchBooks(String term) {
        List<Book> results = new ArrayList<>();
        String searchTerm = term.toLowerCase();
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(searchTerm) ||
                    book.getAuthor().toLowerCase().contains(searchTerm) ||
                    book.getCategory().toLowerCase().contains(searchTerm)) {
                results.add(book);
            }
        }
        return results;
    }

    public void addUser(User user) {
        users.add(user);
        UserObserver observer = new UserObserver(user.getId());
        userObservers.put(user.getId(), observer);
        notificationSubject.attach(observer);
    }

    public User getUserById(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public boolean executeCommand(Command command) {
        boolean success = command.execute();
        if (success) {
            commandLog.add(command.getLog());
        }
        return success;
    }

    public List<String> getCommandLog() {
        return new ArrayList<>(commandLog);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }

    public List<Transaction> getOverdueTransactions() {
        List<Transaction> overdue = new ArrayList<>();
        Date now = new Date();
        for (Transaction t : transactions) {
            if (t.getType().equals("BORROW") && t.getDueDate() != null && now.after(t.getDueDate())) {
                overdue.add(t);
            }
        }
        return overdue;
    }

    public void sendNotification(String userId, String type, String message) {
        String notifId = "N" + System.currentTimeMillis();
        Notification notification = new Notification(notifId, userId, type, message);
        notifications.add(notification);
        notificationSubject.notifyObservers(notification);
    }

    public List<Notification> getUserNotifications(String userId) {
        UserObserver observer = userObservers.get(userId);
        if (observer != null) {
            return observer.getNotifications();
        }
        return new ArrayList<>();
    }

    public double calculateFine(Book book, User user) {
        if (book.getDueDate() == null) {
            return 0.0;
        }

        Date now = new Date();
        if (now.after(book.getDueDate())) {
            long daysOverdue = DateUtil.getDaysBetween(book.getDueDate(), now);
            return user.getFineStrategy().calculateFine((int) daysOverdue);
        }
        return 0.0;
    }

    public Map<String, List<Book>> getBooksByCategory() {
        Map<String, List<Book>> byCategory = new HashMap<>();
        for (Book book : books) {
            byCategory.computeIfAbsent(book.getCategory(), k -> new ArrayList<>()).add(book);
        }
        return byCategory;
    }

    public List<Book> getMostBorrowedBooks(int limit) {
        List<Book> sorted = new ArrayList<>(books);
        sorted.sort((a, b) -> Integer.compare(b.getBorrowHistory().size(), a.getBorrowHistory().size()));
        return sorted.subList(0, Math.min(limit, sorted.size()));
    }

    public List<User> getActiveBorrowers(int limit) {
        List<User> sorted = new ArrayList<>(users);
        sorted.sort((a, b) -> Integer.compare(b.getBorrowHistory().size(), a.getBorrowHistory().size()));
        return sorted.subList(0, Math.min(limit, sorted.size()));
    }
}