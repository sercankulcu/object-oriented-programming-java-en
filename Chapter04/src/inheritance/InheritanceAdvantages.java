package inheritance;

// Advantages of inheritance: AdvancedCalculator uses the methods of
// Calculator without rewriting them and extends it with pow() and factorial().
public class InheritanceAdvantages {

	public static class Calculator {
		private double memory;   // last result

		public double add(int a, int b) {
			memory = a + b;
			return memory;
		}
		public double multiply(int a, int b) {
			memory = a * b;
			return memory;
		}
		public double showMemory() {
			return memory;
		}
	}

	public static class AdvancedCalculator
			extends Calculator {
		// New ability: exponentiation
		public double pow(double base, int pow) {
			double result = 1.0;
			for (int i = 0; i < pow; i++) {
				result *= base;
			}
			return result;
		}
		// factorial(int) is added in the same way
		public long factorial(int n) {
			long result = 1;
			for (int i = 2; i <= n; i++) {
				result *= i;
			}
			return result;
		}
	}

	public static void main(String[] args) {
		AdvancedCalculator h = new AdvancedCalculator();
		System.out.println(h.add(5, 3));         // 8.0  (inherited)
		System.out.println(h.showMemory());      // 8.0  (inherited)
		System.out.println(h.pow(2, 5));         // 32.0 (new)
		System.out.println(h.multiply(4, 6));    // 24.0 (inherited)
		System.out.println(h.factorial(5));      // 120  (new)
	}
}

/* Expected output:
8.0
8.0
32.0
24.0
120
*/
