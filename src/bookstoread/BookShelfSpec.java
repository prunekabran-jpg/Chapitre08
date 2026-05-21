package bookstoread;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.Arrays.asList;
import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("BookShelf Specification")
public class BookShelfSpec {
    private Book effectiveJava;
    private Book codeComplete;
    private Book mythicalManMonth;
    private BookShelf shelf;

    @BeforeEach
    void init() {
        effectiveJava = new Book("Effective Java", "Joshua Bloch",
                LocalDate.of(2008, Month.MAY, 8));
        codeComplete = new Book("Code Complete", "Steve McConnel",
                LocalDate.of(2004, Month.JUNE, 9));
        mythicalManMonth = new Book("The Mythical Man-Month",
                "Frederick Phillips Brooks", LocalDate.of(1975, Month.JANUARY, 1));

        shelf = new BookShelf();
    }

    @Nested
    @DisplayName("is empty")
    class IsEmptyTests {
        @Test
        public void shelfEmptyWhenNoBookAdded() {
            List<Book> books = shelf.books();
            assertTrue(books.isEmpty(), () -> "BookShelf should be empty.");
        }

        @Test
        public void emptyBookShelfWhenAddIsCalledWithoutBooks() {
            shelf.add();
            List<Book> books = shelf.books();
            assertTrue(books.isEmpty(), () -> "BookShelf should be empty.");
        }
    }

    @Nested
    @DisplayName("bookshelf books")
    class BookshelfBooksTests {
        @Test
        void bookshelfContainsTwoBooksWhenTwoBooksAdded() {
            shelf.add(effectiveJava, codeComplete);
            List<Book> books = shelf.books();
            assertEquals(2, books.size(), () -> "BookShelf should have two books.");
        }

        @Test
        void booksReturnedFromBookShelfIsImmutableForClient() {
            shelf.add(effectiveJava, codeComplete);
            List<Book> books = shelf.books();
            try {
                books.add(mythicalManMonth);
                fail(() -> "Should not be able to add book to books");
            } catch (Exception e) {
                assertTrue(e instanceof UnsupportedOperationException,
                        () -> "Should throw UnsupportedOperationException.");
            }
        }
    }

    @Nested
    @DisplayName("arrange books")
    class ArrangeBooksTests {
        @Test
        void bookshelfArrangedByBookTitle() {
            shelf.add(effectiveJava, codeComplete, mythicalManMonth);
            List<Book> books = shelf.arrange();
            List<String> titles = books.stream().map(Book::getTitle).toList();

            assertEquals(asList("Code Complete", "Effective Java", "The Mythical Man-Month"),
                    titles,
                    () -> "Books in a bookshelf should be arranged lexicographically by book title");
        }

        @Test
        void booksInBookShelfAreInInsertionOrderAfterCallingArrange() {
            shelf.add(effectiveJava, codeComplete, mythicalManMonth);
            shelf.arrange();
            List<Book> books = shelf.books();

            assertEquals(asList(effectiveJava, codeComplete, mythicalManMonth),
                    books,
                    () -> "Books in bookshelf are in insertion order");
        }

        @Test
        void bookshelfArrangedByUserProvidedCriteria() {
            shelf.add(effectiveJava, codeComplete, mythicalManMonth);
            List<Book> books = shelf.arrange(Comparator.<Book>naturalOrder().reversed());

            assertEquals(asList(mythicalManMonth, effectiveJava, codeComplete), books, () -> "Books in a bookshelf are arranged in descending order of book title");
        }

        @Test
        void bookshelfArrangedByPublicationDate() {
            shelf.add(effectiveJava, codeComplete, mythicalManMonth);
            List<Book> books = shelf.arrange(Comparator.comparing(Book::getPublishedOn));
            assertEquals(Arrays.asList(mythicalManMonth, codeComplete, effectiveJava), books);
        }
    }

    @Nested
    @DisplayName("group books")
    class GroupBooksTests {
        @Test
        void bookshelfGroupedByPublicationYear() {
            shelf.add(effectiveJava, codeComplete, mythicalManMonth);
            Map<Year, List<Book>> booksByYear = shelf.groupByPublicationYear();

            assertThat(booksByYear)
                    .containsKey(Year.of(2008))
                    .containsKey(Year.of(2004))
                    .containsKey(Year.of(1975));

            assertThat(booksByYear.get(Year.of(2008))).containsExactly(effectiveJava);
        }
    }
}
