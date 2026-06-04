package Inheritance;

public class TestVehicle extends Vehicle{

    static void main() {
            Vehicle Vehicle = new Vehicle();
            TwoWheeler twoWheeler = new TwoWheeler();
        Vehicle.numberOfTires = 4;
        Vehicle.setNumberOfTires(0);
        Vehicle.commute();

        twoWheeler.commute();
    }
}
