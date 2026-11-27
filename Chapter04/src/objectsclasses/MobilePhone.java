package objectsclasses;

// Kinds of methods: instance methods are called through an object,
// class (static) methods through the class name.
public class MobilePhone {
	private String model;
	private static String operatingSystem = "Version 1";

	// Instance method
	public void call(String number) {
		System.out.println(model + " is calling: " + number);
	}

	// Instance method
	public void sendMessage(String to, String msg) {
		System.out.println(to + " <- " + msg);
	}

	// Class method (static)
	public static void updateOS(String newVersion) {
		operatingSystem = newVersion;
	}

	public static void main(String[] args) {
		MobilePhone p = new MobilePhone();
		p.model = "Model X";
		p.call("5551234567");                 // Model X is calling: 5551234567
		p.sendMessage("Ayşe", "Hello");       // Ayşe <- Hello
		System.out.println(operatingSystem);  // Version 1
		MobilePhone.updateOS("Version 2");
		System.out.println(operatingSystem);  // Version 2
	}
}

/* Expected output:
Model X is calling: 5551234567
Ayşe <- Hello
Version 1
Version 2
*/
