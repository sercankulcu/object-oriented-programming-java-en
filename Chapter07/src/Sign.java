// Code coverage example: SignTest only exercises the positive and negative branches,
// the "zero" branch never runs (a coverage tool shows this line in red).
public class Sign {
	public static String sign(int x) {
		if (x > 0) {
			return "positive";
		} else if (x < 0) {
			return "negative";
		}
		return "zero";
	}

	public static void main(String[] args) {
		System.out.println(sign(5));    // positive
		System.out.println(sign(-3));   // negative
		System.out.println(sign(0));    // zero
	}
}

/* Expected output:
positive
negative
zero
*/
