package objectsclasses;

// this in a greeting: this points to whichever object the same
// method is called on.
public class ThisGreeting {

	static class Student {
		private String name;

		public Student(String name) {
			this.name = name;
		}

		public void greet() {
			System.out.println("Hi, I am " + this.name);
		}

		public static void main(String[] args) {
			Student student1 = new Student("Ali");
			Student student2 = new Student("Ayşe");
			student1.greet();   // Hi, I am Ali
			student2.greet();   // Hi, I am Ayşe
		}
	}

	public static void main(String[] args) {
		Student.main(args);
	}
}

/* Expected output:
Hi, I am Ali
Hi, I am Ayşe
*/
