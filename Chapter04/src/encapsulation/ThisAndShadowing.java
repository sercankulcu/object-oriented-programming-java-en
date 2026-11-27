package encapsulation;

// this and shadowing: when a parameter has the same name as the field
// and this. is not written, the assignment goes to the parameter itself.
public class ThisAndShadowing {

	static class DigitalClock {
		private int second;
		public int getSecond() {
			return second;
		}
		public void setSecond(int second) {
			if (second >= 0 && second < 60) {
				this.second = second;
			}
		}
	}

	static class Box {
		private int width;
		public int getWidth() {
			return width;
		}
		public void setWidth(int width) {
			width = width;
		}
	}

	public static void main(String[] args) {
		DigitalClock s = new DigitalClock();
		s.setSecond(20);
		System.out.println(s.getSecond());   // 20

		Box k = new Box();
		k.setWidth(5);
		System.out.println(k.getWidth());    // 0
	}
}

/* Expected output:
20
0
*/
