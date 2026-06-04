package Inheritance;

public class Vehicle {
    public int numberOfTires;
    private int fuelLevel;

    public void setNumberOfTires(int fuel) {
        if( fuel > 0){
            this.fuelLevel = fuel;
        }else{
            System.out.println("Invalid! Enter fuel.");
        }
    }

    public void commute(){
        System.out.printf("I am going from place A to place B using %d tires. \n",numberOfTires);
        System.out.printf("Vehicle fuel level: %d \n", fuelLevel);
    }
}
