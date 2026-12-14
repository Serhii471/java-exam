public class Publisher {
    private String name;
    private String address;
    private int foundationYear;

    public Publisher() {
        this.name = "Невідоме видавництво";
        this.address = "Адресу не вказано";
    }

    public Publisher(String name, String address, int foundationYear) {
        this.name = name;
        this.address = address;
        this.foundationYear = foundationYear;
    }

    public String getName() {
        return name;
    }

    public void displayNameAndAddress() {
        System.out.println("Видавництво: " + name);
        System.out.println("Адреса: " + address);
    }
}
