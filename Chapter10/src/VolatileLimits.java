// The limits of volatile: it provides visibility but counter++ is still not atomic;
// THE RESULT MAY VARY ON EVERY RUN. final and volatile cannot be combined.
public class VolatileLimits {
	static volatile int counter = 0;

	// compile error: illegal combination of modifiers: final and volatile
	// public class FinalVolatile {
	//     private final volatile int x = 5;
	// }
	static class FinalVolatile {
		private final int x = 5;   // a final field is already published safely; volatile is not needed
	}

	public static void main(String[] args) throws InterruptedException {
		// in main:
		Runnable r = () -> {
			for (int i = 0; i < 100_000; i++) counter++;
		};
		Thread a = new Thread(r), b = new Thread(r);
		a.start(); b.start();
		a.join(); b.join();
		System.out.println("volatile counter: " + counter);   // volatile counter: 163299  (varies: 164441, 199332, ...)
		System.out.println(new FinalVolatile().x);            // 5
	}
}

/* Note: the output of this program varies on every run (time measurement, random number or
   thread order); the block below is a sample run. */
/* Expected output:
volatile counter: 177437
5
*/
