package encapsulation;

// DigitalClock class: private fields and a validating setter;
// an invalid value (75) is rejected, the field keeps its old value.
public class ClockTest {

	static class DigitalClock {
		private int hour = 0;
		private int minute = 0;
		private int second = 0;

		public int getSecond() {
			return this.second;
		}

		public void setSecond(int second) {
			if (second >= 0 && second < 60) {
				this.second = second;
			}
		}
	}

	public static void main(String[] args) {
		// in ClockTest.main:
		DigitalClock s = new DigitalClock();
		s.setSecond(45);
		s.setSecond(75);
		System.out.println(s.getSecond());             // 45
		System.out.println(s.hour + " " + s.minute);   // 0 0
	}
}

/* Expected output:
45
0 0
*/
