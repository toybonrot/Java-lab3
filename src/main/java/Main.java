import controllers.BookController;

public class Main {
    public static void main(String[] args) {
        BookController controller = new BookController("C:\\Users\\JA JA\\Desktop\\Books.txt");
        controller.startMenu();
    }
}
