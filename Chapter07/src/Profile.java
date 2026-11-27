// Profile example: String += creates a new object on every pass, StringBuilder uses a single buffer.
// The times vary from machine to machine. With JFR: java -XX:StartFlightRecording=filename=rec.jfr Profile
public class Profile {
	static String concatPlus(int n) {
		String s = "";
		for (int i = 0; i < n; i++) {
			s += i;  // a new String on every pass
		}
		return s;
	}

	static String concatBuilder(int n) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < n; i++) {
			sb.append(i);
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		long t0 = System.nanoTime();
		String a = concatPlus(50_000);
		long t1 = System.nanoTime();
		String b = concatBuilder(50_000);
		long t2 = System.nanoTime();
		long ms1 = (t1 - t0) / 1_000_000;
		long ms2 = (t2 - t1) / 1_000_000;
		System.out.println("+= : " + ms1 + " ms");   // example: += : 873 ms
		System.out.println("SB : " + ms2 + " ms");   // example: SB : 2 ms
		System.out.println(a.equals(b));             // true
	}
}

/* Note: the output of this program varies on every run (timing, random numbers or thread order);
   below is a sample run. */
/* Expected output:
+= : 981 ms
SB : 5 ms
true
*/
