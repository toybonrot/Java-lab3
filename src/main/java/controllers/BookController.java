package controllers;

import models.Book;
import views.BookView;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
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

    private void PressEnterKey() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nНатисніть Enter щоб продовжити.");
        sc.nextLine();
    }

    public void startMenu()
    {
        Scanner sc = new Scanner(System.in);
        String choice;

        do
        {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Показати всі книги.");
            System.out.println("2. Показати книги за автору.");
            System.out.println("3. Показати книги за видавництвом.");
            System.out.println("4. Показати книги виданих пізніше вказаного року.");
            System.out.println("5. Відсортувати книги за видавництвом.");
            System.out.println("0. Вихід\n");
            System.out.println("Ваш вибір: ");
            choice = sc.nextLine();

            switch (choice) {
                case "1":
                    bookView.displayAllBooks(books);
                    PressEnterKey();
                    break;
                case "2":
                    String author;
                    System.out.println("Автор: ");
                    author = sc.nextLine();
                    bookView.displayBookBy(books, author, "author");
                    PressEnterKey();
                    break;
                case "3":
                    String publisher;
                    System.out.println("Видавництво: ");
                    publisher = sc.nextLine();
                    bookView.displayBookBy(books, publisher, "publisher");
                    PressEnterKey();
                    break;
                case "4":
                    int year;
                    System.out.println("Рік: ");
                    year = Integer.parseInt(sc.nextLine());
                    bookView.displayBookBy(books, year, "year");
                    PressEnterKey();
                    break;
                case "5":
                    bookView.SortBooksPublisher(books);
                    PressEnterKey();
                    break;
            }
        }
        while (!choice.equals("0"));
        System.out.println("Завершення роботи...");
    }
}
