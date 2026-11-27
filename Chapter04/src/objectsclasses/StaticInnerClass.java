package objectsclasses;

// static inner class: created without an instance of the outer class.
public class StaticInnerClass {

	static class Outer {
		// A static inner class inside the outer class
		static class StaticInner {
			void display() {
				System.out.println("Static Inner Class");
			}
		}

		public static void main(String[] args) {
			// Access without creating an outer instance
			Outer.StaticInner staticInner = new Outer.StaticInner();
			staticInner.display();   // Static Inner Class
		}
	}

	public static void main(String[] args) {
		Outer.main(args);
	}
}

/* Expected output:
Static Inner Class
*/
