package objectsclasses;

// Design example: Rational hides its representation (num, den); the
// constructor reduces the fraction with the gcd, and the hidden helper
// method cannot be seen from outside.
public class Rational {
	// Representation: hidden fields
	private int num, den;
	// Interface: public constructor and methods
	public Rational(int num, int den) {
		int g = gcd(Math.abs(num), Math.abs(den));
		this.num = num / g;
		this.den = den / g;
	}
	public Rational add(Rational d) {
		int newNum = num * d.den + d.num * den;
		return new Rational(newNum, den * d.den);
	}
	@Override
	public String toString() { return num + "/" + den; }
	// Implementation detail: hidden helper method
	private static int gcd(int a, int b) {
		while (b != 0) { int k = a % b; a = b; b = k; }
		return a;
	}

	public static void main(String[] args) {
		Rational a = new Rational(8, 10);
		Rational b = new Rational(2, 3);
		System.out.println(a);              // 4/5
		System.out.println(a.add(b));       // 22/15

		// Code tracing:
		Rational c = new Rational(6, 8);
		Rational d = new Rational(1, 6);
		System.out.println(c.add(d) + " " + c);   // 11/12 3/4
	}
}

/* Expected output:
4/5
22/15
11/12 3/4
*/
