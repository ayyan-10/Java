import java.util.List;

public class Q10LibraryManagement {
    static abstract class LibraryItem {
        static int createdCount;
        int id, year; String title;
        LibraryItem() { this(0, "Pending", 0); }
        LibraryItem(int id, String title, int year) {
            this.id = id; this.title = title; this.year = year; createdCount++;
        }
        LibraryItem(LibraryItem other) { this(other.id, other.title, other.year); }
        abstract double lateFee(int days);
        void display() { System.out.printf("ID: %d, Title: %s, Year: %d", id, title, year); }
        static int totalCreated() { return createdCount; }
    }
    static class Book extends LibraryItem {
        String author; int pages;
        Book() { this(0, "Pending", 0, "Pending", 0); }
        Book(int id, String title, int year, String author, int pages) {
            super(id, title, year); this.author = author; this.pages = pages;
        }
        Book(Book other) { super(other); author = other.author; pages = other.pages; }
        @Override double lateFee(int days) { return 2.0 * Math.max(0, days); }
        @Override void display() { super.display(); System.out.printf(", Author: %s, Pages: %d", author, pages); }
    }
    static class ReferenceBook extends Book {
        String edition; boolean restricted;
        ReferenceBook() { this(0, "Pending", 0, "Pending", 0, "Pending", true); }
        ReferenceBook(int id, String title, int year, String author, int pages, String edition, boolean restricted) {
            super(id, title, year, author, pages); this.edition = edition; this.restricted = restricted;
        }
        ReferenceBook(ReferenceBook other) { super(other); edition = other.edition; restricted = other.restricted; }
        @Override double lateFee(int days) { return 0; } // Reference books stay in the library and cannot accrue borrowing late fees.
        @Override void display() { super.display(); System.out.printf(", Edition: %s, Restricted: %s", edition, restricted); }
    }
    static class Magazine extends LibraryItem {
        int issueNumber; String publisher;
        Magazine() { this(0, "Pending", 0, 0, "Pending"); }
        Magazine(int id, String title, int year, int issueNumber, String publisher) {
            super(id, title, year); this.issueNumber = issueNumber; this.publisher = publisher;
        }
        Magazine(Magazine other) { super(other); issueNumber = other.issueNumber; publisher = other.publisher; }
        @Override double lateFee(int days) { return Math.max(0, days); }
        @Override void display() { super.display(); System.out.printf(", Issue: %d, Publisher: %s", issueNumber, publisher); }
    }
    public static void main(String[] args) {
        Book book = new Book(1, "Java Basics", 2024, "A. Author", 300);
        Magazine magazine = new Magazine(2, "Science Monthly", 2026, 12, "Science Press");
        List<LibraryItem> items = List.of(book, new ReferenceBook(3, "Encyclopedia", 2020, "Editors", 900, "3rd", true),
            magazine, new Book(), new Magazine(magazine), new ReferenceBook());
        for (LibraryItem item : items) {
            item.display();
            System.out.printf(", 5-day late fee: ₹%.2f%n", item.lateFee(5));
        }
        System.out.println("Total items created: " + LibraryItem.totalCreated());
    }
}
