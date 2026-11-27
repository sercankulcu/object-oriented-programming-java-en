// Synchronized methods: a synchronized instance method uses the monitor of this, a static synchronized
// method uses the monitor of C.class. The two forms are equivalent.
// The method bodies ("...") in the slides are filled in here with a counter increment.
public class SynchronizedMethods {

	// 1) with the synchronized modifier
	static class Modifier {
		static class C {
			int n;
			static int m;
			synchronized void p() { n++; }
			static synchronized void q() { m++; }
			//...
		}
	}

	// 2) the same meaning, with a synchronized block
	static class Block {
		static class C {
			int n;
			static int m;
			void p() { synchronized (this) { n++; } }
			static void q() { synchronized (C.class) { m++; } }
			//...
		}
	}

	public static void main(String[] args) throws InterruptedException {
		Modifier.C c1 = new Modifier.C();
		Block.C c2 = new Block.C();
		Runnable r = () -> {
			for (int i = 0; i < 50_000; i++) {
				c1.p(); Modifier.C.q();
				c2.p(); Block.C.q();
			}
		};
		Thread a = new Thread(r), b = new Thread(r);
		a.start(); b.start();
		a.join(); b.join();
		System.out.println(c1.n + " " + Modifier.C.m);   // 100000 100000
		System.out.println(c2.n + " " + Block.C.m);      // 100000 100000
	}
}

/* Expected output:
100000 100000
100000 100000
*/
