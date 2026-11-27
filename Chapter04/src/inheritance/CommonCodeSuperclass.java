package inheritance;

// Moving common code to the superclass: name, age and info() of Student and
// Teacher move to the Person class; subclasses add only their own difference.
public class CommonCodeSuperclass {

	// Before: the same fields and the same method are repeated in two classes
	static class Before {
		static class Student {
			private String name;
			private int age;
			private double gpa;
			String info() { return name + " (" + age + ")"; }
		}
		static class Teacher {
			private String name;
			private int age;
			private String subject;
			String info() { return name + " (" + age + ")"; }
		}
	}

	// After: the common code is in Person
	static class Person {
		private String name;
		private int age;
		Person(String name, int age) { this.name = name; this.age = age; }
		String info() { return name + " (" + age + ")"; }
	}

	static class Student extends Person {
		private double gpa;
		Student(String name, int age, double gpa) {
			super(name, age);
			this.gpa = gpa;
		}
		@Override String info() {
			return super.info() + ", gpa " + gpa;
		}
	}   // Teacher likewise: adds subject

	static class Teacher extends Person {
		private String subject;
		Teacher(String name, int age, String subject) {
			super(name, age);
			this.subject = subject;
		}
		@Override String info() {
			return super.info() + ", " + subject;
		}
	}

	public static void main(String[] args) {
		// the old classes have no constructor that sets their fields
		System.out.println(new Before.Student().info());    // null (0)
		System.out.println(new Before.Teacher().info());    // null (0)

		System.out.println(new Student("Ece", 20, 3.4).info());          // Ece (20), gpa 3.4
		System.out.println(new Teacher("Murat", 41, "Physics").info());  // Murat (41), Physics
	}
}

/* Expected output:
null (0)
null (0)
Ece (20), gpa 3.4
Murat (41), Physics
*/
