// Control Structures: Example Problems and Exercises. The answer of each part is at the end of the line.
public class ControlExampleProblems {

	// Example Problems (1)
	@SuppressWarnings("fallthrough")
	static void exampleProblems1() {
		// else binds to the nearest if (dangling else)
		int x = 7;
		if (x > 5)
			if (x > 10)
				System.out.println("A");
			else
				System.out.println("B");                       // B

		int s = 0;
		for (int i = 1; i <= 10; i += 3) {
			s += i;
		}
		System.out.println(s);                                 // 22

		int k = 2;
		int points = 0;
		switch (k) {
			case 1:  points += 10;
			case 2:  points += 20;
			case 3:  points += 30;  break;
			case 4:  points += 40;
		}
		System.out.println(points);                            // 50
	}

	// Example Problems (2)
	static void exampleProblems2() {
		int total = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 3 == 0 || i % 5 == 0) {
				total += i;
			}
		}
		System.out.println(total);                             // 2418

		int num = 2024, digits = 0;
		while (num > 0) {
			digits++;
			num /= 10;
		}
		System.out.println(digits);                            // 4
	}

	// Exercises (1)
	static void exercises1() {
		int n = 1;
		while (n < 100) {
			n *= 3;
		}
		System.out.println(n);                                 // 243

		int k = 5;
		do {
			k -= 2;
		} while (k > 0);
		System.out.println(k);                                 // -1

		int count = 0;
		for (int i = 1; i <= 4; i++) {
			for (int j = i; j <= 4; j++) {
				count++;
			}
		}
		System.out.println(count);                             // 10
	}

	// Exercises (2)
	static void exercises2() {
		int t = 0;
		for (int i = 1; i <= 10; i++) {
			if (i % 3 == 0) {
				continue;
			}
			t += i;
		}
		System.out.println(t);                                 // 37

		int i = 10;
		while (i >= 1) {
			System.out.print(i + " ");
			i -= 2;
		}
		System.out.println();                                  // 10 8 6 4 2

		int a = 17, b = 42;
		int max = (a > b) ? a : b;
		System.out.println(max);                               // 42
	}

	public static void main(String[] args) {
		exampleProblems1();
		exampleProblems2();
		exercises1();
		exercises2();
	}
}

/* Expected output:
B
22
50
2418
4
243
-1
10
37
10 8 6 4 2 
42
*/
