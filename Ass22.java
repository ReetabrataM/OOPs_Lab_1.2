import java.util.*;

class Automobile {

    private String make;
    private String type;
    private double maxSpeed;
    private double price;
    private double mileage;
    private String registrationNumber;

    
    public Automobile(String make, String type, double maxSpeed, double price, double mileage, String registrationNumber) {
        this.make = make;
        this.type = type;
        this.maxSpeed = maxSpeed;
        this.price = price;
        this.mileage = mileage;
        this.registrationNumber = registrationNumber;
    }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(double maxSpeed) { this.maxSpeed = maxSpeed; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getMileage() { return mileage; }
    public void setMileage(double mileage) { this.mileage = mileage; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    


    public void displayAutomobileInfo() {
        System.out.println("Make: " + make + ", Type: " + type + ", Reg No: " + registrationNumber);
        System.out.println("Speed: " + maxSpeed + " km/h, Price: $" + price + ", Mileage: " + mileage + " km/l");
    }
}


class Truck extends Automobile {
    private double capacity; 
    private String hoodType;
    private int noOfWheels;

    public Truck(String make, String type, double maxSpeed, double price, double mileage, String registrationNumber, 
                 double capacity, String hoodType, int noOfWheels) {
        
        super(make, type, maxSpeed, price, mileage, registrationNumber);
        this.capacity = capacity;
        this.hoodType = hoodType;
        this.noOfWheels = noOfWheels;
    }

    public double getCapacity() { return capacity; }
    public void setCapacity(double capacity) { this.capacity = capacity; }

    public String getHoodType() { return hoodType; }
    public void setHoodType(String hoodType) { this.hoodType = hoodType; }

    public int getNoOfWheels() { return noOfWheels; }
    public void setNoOfWheels(int noOfWheels) { this.noOfWheels = noOfWheels; }

   
    public void displayTruckInfo() {
        System.out.println("--- Truck Information ---");
        displayAutomobileInfo(); 
        System.out.println("Capacity: " + capacity + " tons, Hood Type: " + hoodType + ", Wheels: " + noOfWheels);
        System.out.println("-------------------------\n");
    }
}


class Car extends Automobile {
    private int noOfDoors;
    private int seatingCapacity;

    public Car(String make, String type, double maxSpeed, double price, double mileage, String registrationNumber, 
               int noOfDoors, int seatingCapacity) {
       
        super(make, type, maxSpeed, price, mileage, registrationNumber);
        this.noOfDoors = noOfDoors;
        this.seatingCapacity = seatingCapacity;
    }

    
    public int getNoOfDoors() { return noOfDoors; }
    public void setNoOfDoors(int noOfDoors) { this.noOfDoors = noOfDoors; }

    public int getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(int seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    
    public void displayCarInfo() {
        System.out.println("--- Car Information ---");
        displayAutomobileInfo();
        System.out.println("Doors: " + noOfDoors + ", Seating Capacity: " + seatingCapacity);
        System.out.println("-----------------------\n");
    }
}

public class Ass22 {
    public static void main(String[] args) {
       
        Truck myTruck = new Truck("Volvo", "Heavy Duty", 120.0, 85000.0, 5.5, "WB-11-TRK-900", 
                                   15.0, "Conventional", 10);
        myTruck.displayTruckInfo();
        
        
        Car myCar = new Car("Toyota", "Sedan", 220.0, 25000.0, 15.0, "WB-02-CAR-452", 
                            4, 5);
        myCar.displayCarInfo();

        System.out.println("Updating Car's price and displaying via getter...");
        myCar.setPrice(23500.0); 
        System.out.println("New Car Price: $" + myCar.getPrice());
    }
}
