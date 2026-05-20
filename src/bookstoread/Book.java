package bookstoread;

import java.time.LocalDate;
import java.util.Objects;

public class Book {
    private final String title;
    private final String author;
    private final LocalDate publishedOn;

    public Book(String title, String author, LocalDate publishedOn) {
        this.title = title;
        this.author = author;
        this.publishedOn = publishedOn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public LocalDate getPublishedOn() { return publishedOn; }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publishedOn=" + publishedOn +
                '}';
    }

    // ✅ equals et hashCode pour comparer directement les objets Book
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return title.equals(book.title) &&
                author.equals(book.author) &&
                publishedOn.equals(book.publishedOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, publishedOn);
    }
}
