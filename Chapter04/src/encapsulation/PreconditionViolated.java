package encapsulation;

// When the precondition is broken: setSecond throws
// IllegalArgumentException for an invalid value, the field keeps its old value.
public class PreconditionViolated {

	static class DigitalClock {
		private int second;

		public int getSecond() {
			return second;
		}

		public void setSecond(int second) {
			if (second < 0 || second > 59)
				throw new IllegalArgumentException(
						"second must be 0-59: " + second);
			this.second = second;
		}
	}

	public static void main(String[] args) {
		DigitalClock s = new DigitalClock();
		try {
			s.setSecond(30);
			s.setSecond(75);
			System.out.println("not reached");
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());   // Error: second must be 0-59: 75
		}
		System.out.println(s.getSecond());                   // 30
	}
}

/* Expected output:
Error: second must be 0-59: 75
30
*/
