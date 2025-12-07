public class Main {
    public static void main(String[] args) {
        Vehicle myCar = new Car("Toyota", "Camry", 2020, 4);
        Vehicle myTruck = new Truck("Ford", "F-150", 2019, 1000);

        myCar.drive();   // Output: driving car...
        myTruck.drive(); // Output: driving truck...
    }
}