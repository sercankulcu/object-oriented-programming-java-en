package objectsclasses;

// Member inner class: tied to an instance of the outer class and reaches
// its private fields; created with outer.new MemberInner().
public class MemberInnerClass {

	static class Outer {
		private int count = 5;         // private field of the outer class

		class MemberInner {            // member inner class
			void display() {
				System.out.println("Member Inner Class, count = " + count);
			}
		}

		public static void main(String[] args) {
			// Access the member inner class through an outer instance
			Outer outer = new Outer();
			Outer.MemberInner memberInner = outer.new MemberInner();
			memberInner.display();   // Member Inner Class, count = 5
			// MemberInner m = new MemberInner();
			// compile error: non-static variable this cannot be
			// referenced from a static context
		}
	}

	public static void main(String[] args) {
		Outer.main(args);
	}
}

/* Expected output:
Member Inner Class, count = 5
*/
