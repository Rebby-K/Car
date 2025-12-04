package Unit5.U5Assignments;

public class CarLab {
    public static void main(String[] args) {
        System.out.println("Total cars at start: " + Car.getTotalCars());

        Car car1 = new Car("PINK", "Toyota", 2020);
        Car car2 = new Car("GREEN", "Ford", 2022, "CUSTOM99");
        Car car3 = new Car(Car.BLUE, "Tesla", 2023, "EV2023");

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);

        car1.setColor("YELLOW");
        car1.setColor(Car.WHITE);
        System.out.println(car1);

        System.out.println("Total cars created: " + Car.getTotalCars());





    }
}
