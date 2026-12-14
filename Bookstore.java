import java.util.ArrayList;
import java.util.List;

public class Bookstore {
    private List<Book> books;

    public Bookstore() {
        this.books = new ArrayList<>();
    }

    public Bookstore(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void displayBooksByPublisher(String publisherName) {
        double totalPrice = 0;
        boolean found = false;

        System.out.println("Книги видавництва \"" + publisherName + "\":");

        for (Book book : books) {
            if (book.getPublisher().getName().equalsIgnoreCase(publisherName)) {
                System.out.println("- " + book.getTitle());
                totalPrice += book.getTotalPrice();
                found = true;
            }
        }

        if (found) {
            System.out.printf("Загальна вартість книг: %.2f грн%n", totalPrice);
        } else {
            System.out.println("Книг цього видавництва не знайдено");
        }
    }
}
