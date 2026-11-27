package objectsclasses;

// Constructor: same name as the class, no return type; gives the
// fields their initial values with this.
public class Constructors {

	static class Student {
		private String name;
		private int id;

		// Constructor: class name, no return type
		public Student(String name, int id) {
			this.name = name;
			this.id = id;
		}
	}

	public static void main(String[] args) {
		// Usage:
		Student s = new Student("Ali", 2012);
		// main in the same file can see the private fields of the inner class
		System.out.println(s.name + " " + s.id);   // Ali 2012
	}
}

/* Expected output:
Ali 2012
*/
