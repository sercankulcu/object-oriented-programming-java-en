package encapsulation;

// private is at class level: the code of Ratio can reach the private
// fields of another Ratio object.
public class RatioExample {

	static class Ratio {
		private int num, den;
		Ratio(int num, int den) {
			this.num = num;
			this.den = den;
		}
		Ratio times(Ratio other) {
			// other's private fields: allowed
			return new Ratio(num * other.num,
							 den * other.den);
		}
		@Override public String toString() {
			return num + "/" + den;
		}
	}

	public static void main(String[] args) {
		// in main:
		Ratio k = new Ratio(2, 3).times(new Ratio(3, 4));
		System.out.println(k);   // 6/12
		// From a class other than Ratio: System.out.println(k.num);
		// compile error: num has private access in Ratio
	}
}

/* Expected output:
6/12
*/
