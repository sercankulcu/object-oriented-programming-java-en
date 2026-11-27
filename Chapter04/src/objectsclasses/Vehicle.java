package objectsclasses;

// No-arg and parameterized constructors: two constructors in the
// same class (constructor overloading).
public class Vehicle {
	private String brand;
	private String model;
	private int year;
	public Vehicle() {                 // no-arg constructor
		brand = "Unknown";
		model = "Unknown";
		year = 0;
	}
	public Vehicle(String brand, String model, int year) {
		this.brand = brand;
		this.model = model;
		this.year = year;
	}
	public void printInfo() {
		System.out.println(brand + " " + model + " " + year);
	}
	public static void main(String[] args) {
		Vehicle v1 = new Vehicle();
		Vehicle v2 = new Vehicle("Renault", "Clio", 2021);
		v1.printInfo();   // Unknown Unknown 0
		v2.printInfo();   // Renault Clio 2021
	}
}

/* Expected output:
Unknown Unknown 0
Renault Clio 2021
*/
