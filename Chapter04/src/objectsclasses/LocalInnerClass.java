package objectsclasses;

// Local inner class: defined inside a method and used only from
// that method.
public class LocalInnerClass {

	static class Outer {
		void outerMethod() {
			class LocalInner {         // defined inside the method
				void display() {
					System.out.println("Local Inner Class");
				}
			}
			// The local inner class is reachable only inside this method
			LocalInner localInner = new LocalInner();
			localInner.display();
		}

		public static void main(String[] args) {
			Outer outer = new Outer();
			outer.outerMethod();   // Local Inner Class
		}
	}

	public static void main(String[] args) {
		Outer.main(args);
	}
}

/* Expected output:
Local Inner Class
*/
