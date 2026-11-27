package encapsulation;

// Access methods: a get and a validating set for each field; invalid
// values are rejected and the clock is not corrupted.
public class AccessMethods {

	static class DigitalClock {
		private int hour = 0;      // 0..23
		private int minute = 0;    // 0..59
		private int second = 0;    // 0..59

		public int getHour() { return hour; }
		public int getMinute() { return minute; }
		public int getSecond() { return second; }

		public void setHour(int hour) {
			if (hour >= 0 && hour < 24) this.hour = hour;
		}
		public void setMinute(int minute) {
			if (minute >= 0 && minute < 60) this.minute = minute;
		}
		public void setSecond(int second) {
			if (second >= 0 && second < 60) this.second = second;
		}

		public void show() {
			System.out.printf("%02d:%02d:%02d%n",
					hour, minute, second);
		}
	}

	public static void main(String[] args) {
		DigitalClock s = new DigitalClock();
		s.setHour(9);
		s.setMinute(5);
		s.setSecond(30);
		s.show();          // 09:05:30
		s.setHour(24);     // rejected
		s.setMinute(-3);   // rejected
		s.show();          // 09:05:30
		System.out.println(s.getHour() + " " + s.getMinute() + " " + s.getSecond());  // 9 5 30
	}
}

/* Expected output:
09:05:30
09:05:30
9 5 30
*/
