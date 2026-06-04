// creating the enum which is string some status.

enum Laptop{
    Macbook(2000) , XPS(2200), Surface, ThinkPad(1500);
    /* 0         1       2         3 */

    private int price;

    Laptop(){
        this.price = 1000;
    }
    Laptop(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
public class Enum_forLaptop {
    static void main() {
        Laptop lp = Laptop.Macbook;
        System.out.println(lp.getPrice());
    }
}
