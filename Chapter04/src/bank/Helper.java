package bank;

// Package access: the non-public Helper class can be used only from
// inside the bank package.
class Helper {     // not public
	static double vat(double amount) {
		return amount * 0.20;
	}

	// access from the same package is free
	public static void main(String[] args) {
		System.out.println(Helper.vat(250.0));   // 50.0
	}
}

/* Expected output:
50.0
*/
