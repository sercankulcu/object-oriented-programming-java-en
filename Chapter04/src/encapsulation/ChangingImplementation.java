package encapsulation;

// Changing the implementation: the internal representation of DigitalClock
// (two fields -> one totalSeconds) changes, the public methods and the
// result stay the same.
public class ChangingImplementation {

	static class Old {
		static class DigitalClock {
			private int minute = 0;
			private int second = 0;
			public int getMinute() {
				return minute;
			}
			public int getSecond() {
				return second;
			}
			public void setMinute(int minute) {
				if (minute >= 0 && minute < 60) {
					this.minute = minute;
				}
			}
			public void setSecond(int second) {
				if (second >= 0 && second < 60) {
					this.second = second;
				}
			}
		}
	}

	static class New {
		static class DigitalClock {
			// seconds elapsed since midnight
			private int totalSeconds = 0;
			public int getMinute() {
				return totalSeconds / 60 % 60;
			}
			public int getSecond() {
				return totalSeconds % 60;
			}
			public void setMinute(int minute) {
				if (minute >= 0 && minute < 60) {
					int diff = minute - getMinute();
					totalSeconds += diff * 60;
				}
			}
			public void setSecond(int second) {
				if (second >= 0 && second < 60) {
					totalSeconds += second - getSecond();
				}
			}
		}
	}

	public static void main(String[] args) {
		Old.DigitalClock e = new Old.DigitalClock();
		e.setMinute(12);
		e.setSecond(45);
		e.setSecond(75);
		e.setSecond(9);
		System.out.println(e.getMinute() + ":"
				+ e.getSecond());   // 12:9

		// Code tracing (new implementation), main:
		New.DigitalClock s = new New.DigitalClock();
		s.setMinute(12);
		s.setSecond(45);
		s.setSecond(75);
		s.setSecond(9);
		System.out.println(s.getMinute() + ":"
				+ s.getSecond());   // 12:9
	}
}

/* Expected output:
12:9
12:9
*/
