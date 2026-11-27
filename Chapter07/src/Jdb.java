public class Jdb { // debugging with jdb; the line numbers are the same as on the slide
	static int square(int x) {
		int result = x * x;
		return result;
	}

	public static void main(String[] args) {
		int sum = 0;
		for (int i = 1; i <= 3; i++) {
			sum += square(i);
		}
		System.out.println("Sum: " + sum);   // Sum: 14
	}
}
// Running:   javac -g Jdb.java   and   jdb Jdb
// Session:   stop at Jdb:4, run, where, locals, cont, print result, clear Jdb:4, cont

/* Expected output:
Sum: 14
*/
