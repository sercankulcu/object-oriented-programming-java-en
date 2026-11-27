// join(): main waits until the compute thread finishes; before join the result is still 0.
public class JoinDemo {
	static long result = 0;
	public static void main(String[] args)
			throws InterruptedException {
		Thread compute = new Thread(() -> {
			long sum = 0;
			for (int i = 1; i <= 1_000_000; i++) {
				sum += i;
			}
			result = sum;
		});
		compute.start();
		System.out.println("before join: " + result);   // before join: 0
		compute.join();   // wait until compute finishes
		System.out.println("after join : " + result);   // after join : 500000500000
	}
}

/* Expected output:
before join: 0
after join : 500000500000
*/
