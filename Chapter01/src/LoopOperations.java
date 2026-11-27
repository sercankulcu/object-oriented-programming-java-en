// Loop operations: Java counterparts of the pseudocode structures
// "while ... do" and "repeat ... until" (while and do-while).
public class LoopOperations {

	// while i > 0 do
	//     set s to s + 1
	//     set i to i - 1
	static void whileLoop() {
		int s = 0, i = 3;
		while (i > 0) {
			s = s + 1;
			i = i - 1;
		}
		System.out.println("s = " + s + ", i = " + i);  // s = 3, i = 0
	}

	// repeat
	//     print k
	//     set k to k + 1
	// until k > n
	static void doWhileLoop() {
		int k = 1, n = 3;
		do {
			System.out.println(k);  // 1 / 2 / 3
			k = k + 1;
		} while (k <= n);
	}

	public static void main(String[] args) {
		whileLoop();
		doWhileLoop();
	}
}

/* Expected output:
s = 3, i = 0
1
2
3
*/
