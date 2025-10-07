package views;

import models.Book;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookView {
    public void displayAllBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Книжок не знайдено.");
        } else  {
            System.out.println("Знайдені книги:");
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }


    public <T> void displayBookBy(List<Book> books, T sortValue, String sortBy) {
        List<Book> sortedBooks = new ArrayList<>();
        switch (sortBy) {
            case "author":
                for (Book b : books) {
                    if (sortValue instanceof String value &&
                            b.getAuthor().equalsIgnoreCase(value)) {
                        sortedBooks.add(b);
                    }
                }
                break;
            case "publisher":
                for (Book b : books) {
                    if (sortValue instanceof String value &&
                            b.getPublisher().equalsIgnoreCase(value)) {
                        sortedBooks.add(b);
                    }
                }
                break;
            case "year":
                for (Book b : books) {
                    if (sortValue instanceof Integer value &&
                            b.getYear() < value) {
                        sortedBooks.add(b);
                    }
                }
        }

        if (sortedBooks.isEmpty()) {
            System.out.println("Книжок не знайдено.");
        } else {
            System.out.println("Знайдені книги:");
            for (Book b : sortedBooks) {
                System.out.println(b);
            }
        }
    }

    public void SortBooksPublisher(List<Book> books) {
        Comparator<Book> publisherComparator = Comparator.comparing(Book::getPublisher);
        books.sort(publisherComparator);
        for (Book b : books) {
            System.out.println(b);
        }
    }
}
