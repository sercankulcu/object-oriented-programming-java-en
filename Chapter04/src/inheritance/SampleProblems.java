package inheritance;

// Sample problems: constructor order, super.print(), dynamic selection, and the
// order in which static and instance initializer blocks run together with this(...).
public class SampleProblems {

	static class A {
		A() { System.out.println("A"); }
		void print() { System.out.println("A.print"); }
	}

	static class B extends A {
		B() { System.out.println("B"); }
		@Override void print() { System.out.println("B.print"); }
	}

	static class C extends B {
		C() { super(); System.out.println("C"); }
		@Override void print() {
			super.print();
			System.out.println("C.print");
		}
	}

	// Student that does not override equals
	static class Student {
		private String name;
		Student(String name) { this.name = name; }
		String getName() { return name; }
	}

	// Sample Problems (2)
	static class Problem2 {
		static class A {
			static { System.out.print("As "); }
			{ System.out.print("Ab "); }
			A() { System.out.print("A "); }
		}
		static class B extends A {
			static { System.out.print("Bs "); }
			{ System.out.print("Bb "); }
			B() { this(0); System.out.print("B "); }
			B(int x) { System.out.print("B" + x + " "); }
		}
	}

	public static void main(String[] args) {
		C c = new C();                       // A B C (each on a separate line)
		c.print();                           // B.print C.print
		A a = new B();                       // A B
		a.print();                           // B.print
		System.out.println(c instanceof A);  // true
		Student o1 = new Student("Ece");
		Student o2 = new Student("Ece");
		System.out.println(o1.equals(o2));   // false (Object's equals compares references)

		new Problem2.B();
		System.out.println();                // As Bs Ab A Bb B0 B
		new Problem2.B(7);
		System.out.println();                // Ab A Bb B7
	}
}

/* Expected output:
A
B
C
B.print
C.print
A
B
B.print
true
false
As Bs Ab A Bb B0 B
Ab A Bb B7
*/
