package OopConcepts.Vehicle;

public class Main {
    public static void main(String[] args) {
        Car benz = new Car("Mercedes", "C-Class", 2022, 45000.00);
        benz.displayInfo();
        benz.start();
        benz.stop();
        // modify the car's attributes using setters
        benz.setBrand("audi");
        benz.setModel("A4");        
        benz.setYear(2023);
        benz.setPrice(50000.00);
        
        benz.displayInfo();
    }
}
