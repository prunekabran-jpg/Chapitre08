package bookstoread;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class BookShelf {
    private List<Book> books = new ArrayList<>();

    public void add(Book... newBooks) {
        books.addAll(Arrays.asList(newBooks));
    }

    public List<Book> arrange() {
        books.sort(Comparator.comparing(Book::getTitle));
        return Collections.unmodifiableList(books);
    }

    public List<Book> books() {
        return Collections.unmodifiableList(books);
    }
}

