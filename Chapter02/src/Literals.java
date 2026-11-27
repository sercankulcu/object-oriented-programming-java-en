// Literals and the precision of decimal numbers.
public class Literals {

	// Literals
	static void literals() {
		System.out.println(2.5e3);        // 2500.0
		System.out.println(7.68e-2);      // 0.0768
		System.out.println(1_000_000);    // 1000000
		System.out.println(0x1F);         // 31
		System.out.println(0b1010);       // 10
		System.out.println(3000000000L);  // 3000000000
		System.out.println("Ali\tVeli\n\"Java\"");  // Ali<tab>Veli / "Java"
	}

	// Precision of Decimal Numbers
	static void precision() {
		System.out.println(1.0 / 3.0);                // 0.3333333333333333
		System.out.println(1.0/3 + 1.0/3 + 1.0/3);    // 1.0
		System.out.println(0.1 + 0.2);                // 0.30000000000000004
		System.out.println(0.1 + 0.2 == 0.3);         // false
		double t = 0.0;
		for (int i = 0; i < 10; i++) t += 0.1;
		System.out.println(t);                        // 0.9999999999999999
		double diff = (0.1 + 0.2) - 0.3;
		System.out.println(Math.abs(diff) < 1e-9);    // true
	}

	public static void main(String[] args) {
		literals();
		precision();
	}
}

/* Expected output:
2500.0
0.0768
1000000
31
10
3000000000
Ali	Veli
"Java"
0.3333333333333333
1.0
0.30000000000000004
false
0.9999999999999999
true
*/
