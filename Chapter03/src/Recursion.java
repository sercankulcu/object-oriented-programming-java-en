import java.util.HashMap;
import java.util.Map;

// Recursion: factorial, sum, Fibonacci, Lucas, Catalan and Bell sequences, digit sum,
// palindrome, GCD, loop equivalents, tail recursion and memoization.
// Versions with the same signature (loop, memoization) are in static nested classes.
public class Recursion {

	// Computing a Factorial
	static int factorial(int n) {
		if (n == 0 || n == 1) {
			return 1;   // base case
		} else {
			return n * factorial(n - 1); // recursion
		}
	}

	// Computing a Sum
	static int sum(int n) {
		if (n == 1) {
			return 1;
		} else {
			return n + sum(n - 1);
		}
	}

	// Fibonacci Sequence
	static int fibonacci(int n) {
		if (n <= 1) {
			return n;
		} else {
			return fibonacci(n - 1) + fibonacci(n - 2);
		}
	}

	// Lucas Sequence
	static int lucas(int n) {
		if (n == 0) {
			return 2;
		} else if (n == 1) {
			return 1;
		} else {
			return lucas(n - 1) + lucas(n - 2);
		}
	}

	// Catalan Sequence
	static long catalan(int n) {
		if (n <= 1) {
			return 1;
		}
		long result = 0;
		for (int i = 0; i < n; i++) {
			result += catalan(i) * catalan(n - i - 1);
		}
		return result;
	}

	// Bell Sequence
	static int bell(int n) {
		if (n == 0) { return 1; }
		int count = 0;
		for (int k = 0; k < n; k++) {
			count += choose(n - 1, k) * bell(k);
		}
		return count;
	}

	static int choose(int n, int k) {       // C(n, k)
		return factorial(n) / (factorial(k) * factorial(n - k));
	}

	// Thinking Recursively
	static int countDigits(int n) {
		if (n < 10) {                       // base case
			return 1;
		}
		return 1 + countDigits(n / 10);     // reduce + combine
	}

	// Digit Sum
	static int digitSum(int n) {
		if (n < 0) {
			return digitSum(-n);
		} else if (n < 10) {
			return n;
		} else {
			return digitSum(n / 10) + (n % 10);
		}
	}

	// Palindrome Check
	static boolean isPalindrome(String s) {
		if (s.length() <= 1) {
			return true;
		} else if (s.charAt(0) == s.charAt(s.length() - 1)) {
			return isPalindrome(s.substring(1, s.length() - 1));
		}
		return false;
	}

	// Greatest Common Divisor
	static int gcd(int x, int y) {
		if (y == 0) {
			return x;
		}
		return gcd(y, x % y);
	}

	// Factorial, Digit Sum and Palindrome: with a Loop
	static class Loop {
		static int factorial(int n) {
			int product = 1;
			for (int i = 1; i <= n; i++) {
				product *= i;
			}
			return product;
		}

		static int digitSum(int n) {
			int sum = 0;
			int rest = Math.abs(n);
			while (rest > 0) {
				sum += rest % 10;
				rest /= 10;
			}
			return sum;
		}

		static boolean isPalindrome(String s) {
			s = s.toLowerCase();
			int len = s.length();
			for (int i = 0; i < len / 2; i++) {
				if (s.charAt(i) != s.charAt(len - 1 - i)) {
					return false;
				}
			}
			return true;
		}
	}

	// Tail-Recursive Examples: the last job is the recursive call
	static int digitSum(int num, int sum) {
		if (num == 0) {
			return sum;
		} else {
			return digitSum(num / 10,
					sum + num % 10);
		}
	}

	static int factorial(int n, int acc) {
		if (n == 0) {
			return acc;
		} else {
			return factorial(n - 1, n * acc);
		}
	}

	// Memoization: Fibonacci
	static class MemoFibonacci {
		static Map<Integer, Long> memo = new HashMap<>();

		static long fibonacci(int n) {
			if (memo.containsKey(n)) {
				return memo.get(n);    // computed before
			}
			if (n == 0 || n == 1) {
				return n;
			}
			long result = fibonacci(n - 1) + fibonacci(n - 2);
			memo.put(n, result);       // store the result
			return result;
		}
	}

	// Factorial with Memoization
	static class MemoFactorial {
		static Map<Integer, Long> memo = new HashMap<>();

		static long factorial(int n) {
			if (memo.containsKey(n)) {
				return memo.get(n);
			}
			if (n == 0 || n == 1) {
				return 1;
			}
			long result = n * factorial(n - 1);
			memo.put(n, result);
			return result;
		}
	}

	// Example Problems (1)
	static void write(int n) {
		if (n == 0) return;
		System.out.print(n + " ");
		write(n - 1);
	}
	static void write2(int n) {
		if (n == 0) return;
		write2(n - 1);
		System.out.print(n + " ");
	}
	static int mystery(int a, int b) {
		if (b == 0) return 0;
		return a + mystery(a, b - 1);
	}

	// Example Problems (2)
	static String reverse(String s) {
		if (s.isEmpty()) return "";
		return reverse(s.substring(1)) + s.charAt(0);
	}

	public static void main(String[] args) {
		System.out.println(factorial(4));                      // 24
		System.out.println(sum(5));                            // 15
		System.out.println(fibonacci(4));                      // 3

		StringBuilder fib = new StringBuilder();
		StringBuilder luc = new StringBuilder();
		for (int n = 0; n <= 10; n++) {
			fib.append(fibonacci(n)).append(' ');
			luc.append(lucas(n)).append(' ');
		}
		System.out.println(fib);                               // 0 1 1 2 3 5 8 13 21 34 55
		System.out.println(luc);                               // 2 1 3 4 7 11 18 29 47 76 123

		StringBuilder cat = new StringBuilder();
		for (int n = 0; n <= 9; n++) {
			cat.append(catalan(n)).append(' ');
		}
		System.out.println(cat);                               // 1 1 2 5 14 42 132 429 1430 4862

		StringBuilder bel = new StringBuilder();
		for (int n = 0; n <= 7; n++) {
			bel.append(bell(n)).append(' ');
		}
		System.out.println(bel);                               // 1 1 2 5 15 52 203 877

		System.out.println(countDigits(48729) + " " + countDigits(7));   // 5 1
		System.out.println(digitSum(-48729));                  // 30
		System.out.println(digitSum(-357));                    // 15
		System.out.println(isPalindrome("kayak") + " " + isPalindrome("abba")
				+ " " + isPalindrome("java") + " " + isPalindrome("racecar"));   // true true false true
		System.out.println(gcd(444, 93));                      // 3

		// With a loop
		System.out.println(Loop.factorial(4));                 // 24
		System.out.println(Loop.digitSum(-357));               // 15
		System.out.println(Loop.isPalindrome("Kepek"));        // true

		// Tail recursion
		System.out.println(factorial(4, 1));                   // 24
		System.out.println(digitSum(48729, 0));                // 30

		// Memoization
		System.out.println(MemoFibonacci.fibonacci(4));        // 3
		System.out.println(MemoFibonacci.fibonacci(50));       // 12586269025
		System.out.println(MemoFactorial.factorial(20));       // 2432902008176640000

		// Example Problems
		write(3);
		System.out.println();                                  // 3 2 1
		write2(3);
		System.out.println();                                  // 1 2 3
		System.out.println(mystery(4, 3));                     // 12  (a * b)
		try {
			System.out.println(mystery(4, -1));                // b is never 0
		} catch (StackOverflowError e) {
			System.out.println("mystery(4, -1): " + e);        // mystery(4, -1): java.lang.StackOverflowError
		}
		System.out.println(reverse("java"));                   // avaj
	}
}

/* Expected output:
24
15
3
0 1 1 2 3 5 8 13 21 34 55 
2 1 3 4 7 11 18 29 47 76 123 
1 1 2 5 14 42 132 429 1430 4862 
1 1 2 5 15 52 203 877 
5 1
30
15
true true false true
3
24
15
true
24
30
3
12586269025
2432902008176640000
3 2 1 
1 2 3 
12
mystery(4, -1): java.lang.StackOverflowError
avaj
*/
