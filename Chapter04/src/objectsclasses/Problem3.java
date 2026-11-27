package objectsclasses;

// Sample problem 3: a static block runs once when the class is first
// used; the instance initializer and the constructor run for every object.
public class Problem3 {

	static class A {
		static { System.out.print("S"); }
		{ System.out.print("I"); }
		A() { System.out.print("C"); }
	}

	public static void main(String[] args) {
		System.out.print("M");
		new A();
		new A();
		System.out.println();   // MSICIC
	}
}

/* Expected output:
MSICIC
*/
