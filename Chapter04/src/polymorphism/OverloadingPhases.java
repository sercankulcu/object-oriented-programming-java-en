package polymorphism;

// Overloading phases: 1) widening and subtype, 2) boxing/unboxing,
// 3) variable number of arguments. If a candidate is found in the first phase, the others are skipped.
public class OverloadingPhases {

	static void p(String s) { System.out.println(s); }

	static void f(long x)    { p("f(long)"); }
	static void f(Integer x) { p("f(Integer)"); }
	static void f(Object x)  { p("f(Object)"); }
	static void f(int... x)  { p("f(int...)"); }

	public static void main(String[] args) {
		byte b = 1;
		f(5);                    // f(long)
		f(b);                    // f(long)
		f(Integer.valueOf(5));   // f(Integer)
		f("x");                  // f(Object)
		f(2.5);                  // f(Object)
		f();                     // f(int...)
		f(1, 2);                 // f(int...)

		// Sample Problem 4
		short s = 3;
		f(s);                    // f(long)
		f('A');                  // f(long)
		f(Long.valueOf(4));      // f(Object)
	}
}

/* Expected output:
f(long)
f(long)
f(Integer)
f(Object)
f(Object)
f(int...)
f(int...)
f(long)
f(long)
f(Object)
*/
