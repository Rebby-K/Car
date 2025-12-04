package Unit5.U5Assignments;

public class Car {
    static final String BLACK = "Black";
    static final String WHITE = "White";
    static final String PINK = "Pink";
    static final String RED = "Red";
    static final String BLUE = "Blue";

    private String color;
    private final String model;
    private int year;
    private static String vin;
    private static int totalCars = 0;

    public Car(String color, String model, int year, String vin) {
        if(color.equals(BLACK) || color.equals(WHITE) ||color.equals(PINK) ||color.equals(RED) ||color.equals(BLUE)) {
            this.color = color;
        } else {
            this.color = BLACK;
        }

        if(year >= 1900) {
            this.year = year;
        } else {
            System.out.println("Enter a valid year");
        }
        this.model = model;
        this.vin = vin;
        totalCars ++;

    }

    public Car(String color, String model, int year) {
        this(color, model, year, "VIN" + (totalCars + 1));
    }


    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if(color.equals(BLACK) || color.equals(WHITE) ||color.equals(PINK) ||color.equals(RED) ||color.equals(BLUE)) {
            this.color = color;
        }
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public static String getVin() {
        return vin;
    }

    public static int getTotalCars() {
        return Car.totalCars;
    }

    public String toString() {
        return year + " " + color + " " + model + " " + "(VIN: " + vin + ")";
    }

}
