package Abstraction;

public class TestAbstraction {
    static void main() {

    // abstract class not meke object.
//    Abstraction.Vehicle veh = new Abstraction.Vehicle(3);

        Car car = new Car();
        car.commute();
        car.makeStartSound();
    }

}
