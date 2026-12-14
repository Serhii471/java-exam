import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bookstore bookstore = new Bookstore();

        System.out.print("Введіть кількість книг: ");
        int bookCount = readInt(scanner);

        for (int i = 0; i < bookCount; i++) {
            System.out.println("\nКнига " + (i + 1));

            System.out.print("Назва видавництва: ");
            String publisherName = scanner.nextLine();

            System.out.print("Адреса видавництва: ");
            String publisherAddress = scanner.nextLine();

            System.out.print("Рік заснування видавництва: ");
            int foundationYear = readInt(scanner);

            Publisher publisher = new Publisher(
                    publisherName, publisherAddress, foundationYear);

            System.out.print("Назва книги: ");
            String title = scanner.nextLine();

            System.out.print("Рік видання: ");
            int publicationYear = readInt(scanner);

            System.out.print("Кількість сторінок: ");
            int pageCount = readInt(scanner);

            System.out.print("Кількість примірників: ");
            int copies = readInt(scanner);

            System.out.print("Ціна одного примірника: ");
            double price = readDouble(scanner);

            Book book = new Book(title, publisher, publicationYear,
                    pageCount, copies, price);
            bookstore.addBook(book);
        }

        System.out.println("\nПовна інформація про книги");
        for (Book book : bookstore.getBooks()) {
            System.out.println();
            book.displayFullInfo();
            book.getPublisher().displayNameAndAddress();
        }

        System.out.print("\nВведіть назву видавництва для пошуку: ");
        String publisherName = scanner.nextLine();
        bookstore.displayBooksByPublisher(publisherName);

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введіть ціле число: ");
            scanner.nextLine();
        }

        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Введіть число: ");
            scanner.nextLine();
        }

        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
