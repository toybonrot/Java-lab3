package views;

import models.Book;
import java.util.Comparator;
import java.util.List;

public class BookView {

    public void displayBooksList(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Книжок не знайдено.");
        }
        else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public void Ask(String title) {
        System.out.println(title);
    }

    public void PrintMenu(){
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Показати всі книги.");
        System.out.println("2. Показати книги за автору.");
        System.out.println("3. Показати книги за видавництвом.");
        System.out.println("4. Показати книги виданих пізніше вказаного року.");
        System.out.println("5. Відсортувати книги за видавництвом.");
        System.out.println("0. Вихід\n");
        System.out.println("Ваш вибір: ");
    }
}
