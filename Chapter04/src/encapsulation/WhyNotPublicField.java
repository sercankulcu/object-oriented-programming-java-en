package encapsulation;

// Why not a public field: an invalid value can be written to a public
// field; a private field and a validating setter prevent this.
public class WhyNotPublicField {

	static class Before {
		static class Clock {
			public int second;
		}
	}

	static class After {
		static class Clock {
			private int second;
			public void setSecond(int s) {
				if (s >= 0 && s < 60) second = s;
			}
		}
	}

	public static void main(String[] args) {
		Before.Clock s = new Before.Clock();
		// in another class:
		s.second = -5;   // accepted!
		System.out.println(s.second);    // -5

		After.Clock t = new After.Clock();
		t.setSecond(-5);                 // rejected
		System.out.println(t.second);    // 0 (read from the same file)
	}
}

/* Expected output:
-5
0
*/
