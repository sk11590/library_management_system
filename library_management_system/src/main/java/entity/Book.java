package entity;

import java.time.LocalDate;

public class Book {
    
    private int book_id;
    private String title;
    private String author;
    private LocalDate published_date;
    private LocalDate issue_date;
    private Status status;
    private double price;
    private int library_id;

    // Getters and Setters
    public int getBook_id() {
        return book_id;
    }

    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getPublished_date() {
        return published_date;
    }

    public void setPublished_date(LocalDate published_date) {
        this.published_date = published_date;
    }

    public LocalDate getIssue_date() {
        return issue_date;
    }

    public void setIssue_date(LocalDate issue_date) {
        this.issue_date = issue_date;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getLibrary_id() {
        return library_id;
    }

    public void setLibrary_id(int library_id) {
        this.library_id = library_id;
    }

    // toString()
    @Override
    public String toString() {
        return "Book [book_id=" + book_id + 
               ", title=" + title + 
               ", author=" + author + 
               ", price=" + price +
               ", published_date=" + published_date +
               ", issue_date=" + issue_date + 
               ", status=" + status +
               ", library_id=" + library_id + "]";
    }
}
