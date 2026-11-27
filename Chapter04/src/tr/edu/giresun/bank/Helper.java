// tr/edu/giresun/bank/Helper.java
package tr.edu.giresun.bank;

// Package naming: a package starting with the reversed domain name (tr.edu.giresun);
// because Helper is package-private, it is not visible even from a subpackage.
class Helper {                  // package-private
	static double vat(double t) { return t * 0.20; }

	// access from the same package is free
	public static void main(String[] args) {
		System.out.println(vat(100));   // 20.0
	}
}

/* Expected output:
20.0
*/
