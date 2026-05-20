package P3_abstract_class;

public class TestShapes {

    static void main() {
//        Shape shape = new Shape(); // abstract class

        Circle circle = new Circle(5);
        Square square  = new Square(10.3);

        System.out.printf("Area of circle is %5.2f \n", circle.calculateArea());
        System.out.printf("Area of square is %5.2f \n", square.calculateArea());
    }
}
