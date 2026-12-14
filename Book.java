public class Book {
    private String title;
    private Publisher publisher;
    private int publicationYear;
    private int pageCount;
    private int copies;
    private double price;

    public Book() {
        this.title = "Невідома книга";
        this.publisher = new Publisher();
    }

    public Book(String title, Publisher publisher, int publicationYear,
                int pageCount, int copies, double price) {
        this.title = title;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
        this.pageCount = pageCount;
        this.copies = copies;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public Publisher getPublisher() {
        return publisher;
    }

    public double getTotalPrice() {
        return price * copies;
    }

    public void displayFullInfo() {
        System.out.println("Назва книги: " + title);
        System.out.println("Видавництво: " + publisher.getName());
        System.out.println("Рік видання: " + publicationYear);
        System.out.println("Кількість сторінок: " + pageCount);
        System.out.println("Кількість примірників: " + copies);
        System.out.printf("Ціна одного примірника: %.2f грн%n", price);
    }
}
