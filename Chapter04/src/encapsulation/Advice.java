package encapsulation;

// Advice: helper methods are private; from outside only the public
// setGrade is used.
public class Advice {

	static class Student {
		private int grade;
		private boolean isValid(int value) {
			return value >= 0 && value <= 100;
		}
		public void setGrade(int grade) {
			if (isValid(grade)) this.grade = grade;
		}
	}

	public static void main(String[] args) {
		Student o = new Student();
		o.setGrade(120);                 // rejected
		System.out.println(o.grade);     // 0
		o.setGrade(75);
		System.out.println(o.grade);     // 75
		// from another class: o.isValid(50);
		// compile error: isValid(int) has private access in Student
	}
}

/* Expected output:
0
75
*/
