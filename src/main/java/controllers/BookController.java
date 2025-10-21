package controllers;

import models.Book;
import views.BookView;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.io.IOException;
import java.util.Scanner;

public class BookController {
    private List<Book> books = new ArrayList<>();
    private final BookView bookView = new BookView();

    public BookController(String path) {
        List<Book> books = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] bookData = line.split(";");
                if (bookData.length == 6) {
                    String title = bookData[0];
                    String author = bookData[1];
                    String publisher = bookData[2];
                    int year = Integer.parseInt(bookData[3]);
                    int pages = Integer.parseInt(bookData[4]);
                    double price = Double.parseDouble(bookData[5]);
                    books.add(new Book(title, author, publisher, year, pages, price));
                }
            }
            this.books = books;
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public <T> void GetBookBy(T sortValue, String sortBy) {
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
                break;
        }
        bookView.displayBooksList(sortedBooks);
    }

    public void SortBooksPublisher() {
        Comparator<Book> publisherComparator = Comparator.comparing(Book::getPublisher);
        books.sort(publisherComparator);
        bookView.displayBooksList(books);
    }

    private void PressEnterKey() {
        Scanner sc = new Scanner(System.in);
        bookView.Ask("\nНатисніть Enter щоб продовжити.");
        sc.nextLine();
    }

    public void start()
    {
        Scanner sc = new Scanner(System.in);
        String choice;

        do
        {
            bookView.PrintMenu();
            choice = sc.nextLine();

            switch (choice) {
                case "1":
                    bookView.displayBooksList(books);
                    PressEnterKey();
                    break;
                case "2":
                    String author;
                    bookView.Ask("Автор: ");
                    author = sc.nextLine();
                    GetBookBy(author, "author");
                    PressEnterKey();
                    break;
                case "3":
                    String publisher;
                    bookView.Ask("Видавництво: ");
                    publisher = sc.nextLine();
                    GetBookBy(publisher, "publisher");
                    PressEnterKey();
                    break;
                case "4":
                    int year;
                    bookView.Ask("Рік: ");
                    year = Integer.parseInt(sc.nextLine());
                    GetBookBy(year, "year");
                    PressEnterKey();
                    break;
                case "5":
                    SortBooksPublisher();
                    PressEnterKey();
                    break;
            }
        }
        while (!choice.equals("0"));
        System.out.println("Завершення роботи...");
    }
}
