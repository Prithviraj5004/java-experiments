
    abstract class Vehicle {
String brand;
String model;
int topspeed;
String Fueltype;
String Price;

public Vehicle(String brand, String model, int topspeed, String Fueltype, String Price) {
this.brand = brand;
this.model = model;
this.topspeed = topspeed;
this.Fueltype = Fueltype;
this.Price = Price;
}
}

class Car extends Vehicle {
private int Mileage;

public Car(String brand, String model, int topspeed, String Fueltype, String Price, int Mileage) {
super(brand, model, topspeed, Fueltype, Price);
this.Mileage = Mileage;
}

public void Printdetails() {
System.out.println("----------Car Details-----------");
System.out.println("Brand: " + brand + "\n Model: " + model + "\n TopSpeed: " + topspeed + "\n Fuel Type: " + Fueltype + "\n Price: " + Price + "\n Mileage: " + Mileage);
}
}

class Truck extends Vehicle {
private int loadCapacity;

public Truck(String brand, String model, int topspeed, String Fueltype, String Price, int loadCapacity)
{
super(brand, model, topspeed, Fueltype, Price);
this.loadCapacity = loadCapacity;
}

public void Printdetails() {
System.out.println("----------Truck Details-----------");
System.out.println("Brand: " + brand + "\n Model: " + model + "\n TopSpeed: " + topspeed + "\n Fuel Type: " + Fueltype + "\n Price: " + Price + "\n Load Capacity: " + loadCapacity);
}
}

class Bike extends Vehicle {
private String type;

public Bike(String brand, String model, int topspeed, String Fueltype, String Price, String type) {

super(brand, model, topspeed, Fueltype, Price);
this.type = type;
}

public void Printdetails() {
System.out.println("----------Bike Details-----------");
System.out.println("Brand: " + brand + "\n Model: " + model + "\n TopSpeed: " + topspeed + "\n Fuel Type: " + Fueltype + "\n Price: " + Price + "\n Type: " + type);
}
}

public class Exp6 {
public static void main(String[] args) {
Car c1 = new Car("Volve", "XC-90", 250, "Petrol", "1.2 Cr", 13);
Truck t1 = new Truck("Volvo", "FH-16", 140, "Diesel", "85 Lakh", 20);
Bike b1 = new Bike(" Royal Enfield", " Intercontinental GT 650", 180, "Petrol", "5 Lakh", "Cruiser Bike");
c1.Printdetails();
t1.Printdetails();
b1.Printdetails();
}
}
    

