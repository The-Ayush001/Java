package P1_Library;

public class Main {
    static void main() {
        Book b = new Book("001", "Java Basics", "James", "12345");
        Magazine m = new Magazine("002", "Tech Monthly", "Editor", "19/11/2025");
        DVD d = new DVD("003", "Inception", "Nolan", 148);

        b.display();
        b.checkout();
        b.returnItem();

        System.out.println();

        m.display();
        m.checkout();

        System.out.println();

        d.display();
    }
}
