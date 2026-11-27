package inheritance;

// Restricting the view of an object: a variable of type Part sees only
// the Part portion of a Tire object; for a Tire-specific method instanceof and a cast are needed.
public class RestrictingView {

	static class Part {
		private String brand;
		private String serialNo;
		Part(String brand, String serialNo) {
			this.brand = brand;
			this.serialNo = serialNo;
		}
		String getBrand() { return brand; }
		String serialNumber() { return serialNo; }
	}

	static class Tire extends Part {
		private String size;
		private boolean winter;
		Tire(String brand, String serialNo, String size, boolean winter) {
			super(brand, serialNo);
			this.size = size;
			this.winter = winter;
		}
		String getSize() { return size; }
		boolean isWinter() { return winter; }
	}

	public static void main(String[] args) {
		Part p = new Tire("Petlas", "XYZ-123", "225/45R17", true);
		System.out.println(p.serialNumber());   // XYZ-123   (allowed)
		// p.isWinter()                         // not allowed
		// compile error: cannot find symbol
		//   symbol:   method isWinter()
		//   location: variable p of type Part

		// type check first, then downcast
		if (p instanceof Tire) {
			Tire l = (Tire) p;
			System.out.println(l.isWinter() + " " + l.getSize());   // true 225/45R17
		}
	}
}

/* Expected output:
XYZ-123
true 225/45R17
*/
