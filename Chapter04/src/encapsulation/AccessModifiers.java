package encapsulation;

// Access modifiers: the class and method are public, the fields are
// private; another class reaches the field through a method, not directly.
public class AccessModifiers {

	static class Student {      // public to everyone
		private String name;    // hidden field
		private int grade;      // hidden field

		public int getGrade() { // public method
			return grade;
		}
	}

	static class DigitalClock {
		private int second;
		public int getSecond() {
			return second;
		}
	}

	// access attempt to a private field (in a separate Test class):
	// DigitalClock s = new DigitalClock();
	// s.second = 75;
	// Test.java:4: error: second has private access in DigitalClock
	static class Test {
		public static void main(String[] args) {
			DigitalClock s = new DigitalClock();
			System.out.println(s.getSecond());   // 0
		}
	}

	public static void main(String[] args) {
		Student o = new Student();
		System.out.println(o.getGrade());        // 0
		System.out.println(o.name);              // null (access from the same file)
		Test.main(args);                         // 0
	}
}

/* Expected output:
0
null
0
*/
