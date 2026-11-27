package objectsclasses;

// The dot operator: fields and methods of an object are reached with a
// dot; a method takes another Phone object as a parameter.
public class Phone {
	String number;
	public Phone(String number) {
		this.number = number;
	}
	public void call(Phone phone) {
		System.out.println(number + " calling: " + phone.number);
	}
	public void sendMessage(Phone phone, String msg) {
		System.out.println(phone.number + " <- " + msg);
	}
	public void openCamera() {
		System.out.println(number + " opened the camera.");
	}
	public static void main(String[] args) {
		Phone phone1 = new Phone("5551234567");
		Phone phone2 = new Phone("5051234567");
		phone1.call(phone2);                  // 5551234567 calling: 5051234567
		phone2.sendMessage(phone1, "Hello!"); // 5551234567 <- Hello!
		phone1.openCamera();                  // 5551234567 opened the camera.
	}
}

/* Expected output:
5551234567 calling: 5051234567
5551234567 <- Hello!
5551234567 opened the camera.
*/
