package objectsclasses;

// Anonymous inner class: a nameless, single-use class that
// implements an interface on the spot.
public class AnonymousInnerClass {

	interface MyInterface {
		void myMethod();
	}

	static class Outer {
		public static void main(String[] args) {
			// Usually implements interfaces or abstract classes
			MyInterface myInterface = new MyInterface() {
				@Override
				public void myMethod() {
					System.out.println("Anonymous Inner Class");
				}
			};
			myInterface.myMethod();   // Anonymous Inner Class
		}
	}

	public static void main(String[] args) {
		Outer.main(args);
	}
}

/* Expected output:
Anonymous Inner Class
*/
