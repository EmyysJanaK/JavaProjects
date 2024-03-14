package OopConcepts.Vehicle;

public class Car {
    //instances (Attributes)
    private String brand;
    private String model;
    private int year;
    private double price;

    //constructor
    public Car(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    //Methods(Behavior)
    public void start() {
        System.out.println("The car is starting.");
    }
    public void stop() {
        System.out.println("The car is stopping.");
    }
    public void displayInfo() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year: " + year);
        System.out.println("Car Price: $" + price);
    }
    // Getters and Setters
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }   
    public void setModel(String model) {
        this.model = model;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    // @Override
    // public String toString() {
    //     return "Car{" +
    //             "brand='" + brand + '\'' +
    //             ", model='" + model + '\'' +
    //             ", year=" + year +
    //             ", price=" + price +
    //             '}';
    // }
    // @Override
    // public boolean equals(Object obj) {
    //     if (this == obj) return true;
    //     if (obj == null || getClass() != obj.getClass()) return false;
    //     Car car = (Car) obj;
    //     return year == car.year &&
    //             Double.compare(car.price, price) == 0 &&
    //             brand.equals(car.brand) &&
    //             model.equals(car.model);
    // }


    
}
