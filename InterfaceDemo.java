package interfacing;
//Interface 1
interface Vehicle {
 void start();
 void stop();

 // default method (Java 8+)
 default void fuelType() {
     System.out.println("Fuel type not specified");
 }
}

//Interface 2
interface Electric {
 void chargeBattery();
}

//Class implementing multiple interfaces
class Car implements Vehicle {
 public void start() {
     System.out.println("Car is starting");
 }

 public void stop() {
     System.out.println("Car has stopped");
 }

 public void fuelType() {
     System.out.println("Car uses Petrol or Diesel");
 }
}

//Another class implementing multiple interfaces
class ElectricBike implements Vehicle, Electric {
 public void start() {
     System.out.println("Electric Bike is starting");
 }

 public void stop() {
     System.out.println("Electric Bike has stopped");
 }

 public void chargeBattery() {
     System.out.println("Battery is charging");
 }

 public void fuelType() {
     System.out.println("Electric Bike uses Electricity");
 }
}

//Main class
public class InterfaceDemo {
 public static void main(String[] args) {

     Vehicle car = new Car();
     Vehicle eBike = new ElectricBike();

     System.out.println("---- Car ----");
     car.start();
     car.fuelType();
     car.stop();

     System.out.println("\n---- Electric Bike ----");
     eBike.start();
     eBike.fuelType();
     eBike.stop();

     // Interface reference for Electric
     Electric eb = new ElectricBike();
     eb.chargeBattery();
 }
}
