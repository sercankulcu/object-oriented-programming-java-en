import java.util.Scanner;

// Methods: pass by value, array parameter, the Math class, local variables and scope,
// lifetime, functional abstraction, decomposing a problem and moving repeated code into a method.
public class Methods {

	// static and Calling Through an Object: a static method is called directly from main
	static int add(int num1, int num2) {
		return num1 + num2;
	}

	// Pass by Value: the method changes the copy, the caller's variable stays the same
	static void increase(int num) {
		num = num + 10;
		System.out.println("increase: " + num);
	}

	// Array Parameter: a copy of the reference arrives; the array contents change, but x and d do not change outside
	static void modify(int[] d, int x) {
		d[0] = 50;
		x = 50;
		d = new int[2];
		d[1] = 50;
	}

	// Local Variable: result exists only inside the multiply method
	static class LocalVariable {
		public int multiply(int num1, int num2) {
			int result = num1 * num2; // 'result' is a local variable
			return result;
		}
		public void otherMethod() {
			multiply(2, 3);
			// System.out.println(result);  // ERROR
			// compile error: cannot find symbol, symbol: variable result
			System.out.println(multiply(2, 3));   // fixed: the returned value is used
		}
	}

	// Name Clash: a variable with the same name cannot be declared in an inner block of the same method
	static class NameClash {
		public void method() {
			int outerVar = 10;
			{
				// int outerVar = 5;  // ERROR
				// compile error: variable outerVar is already defined in method method()
				int innerVar = 5;     // fixed: a different name
				System.out.println(outerVar + " " + innerVar);
			}
		}
	}

	// Lifetime Tracing: a class field lives for the whole program, a local variable for the call
	static int callCount = 0;  // class field
	static int multiply(int num1, int num2) {
		callCount++;
		int result = num1 * num2;
		return result;
	}

	// Functional Abstraction: the user knows only the signature; "returns true if num is prime"
	static boolean isPrime(int num) {
		if (num < 2) return false;
		for (int divisor = 2; divisor * divisor <= num; divisor++) {
			if (num % divisor == 0) return false;
		}
		return true;
	}

	// Decomposing a Problem: reading, computing and deciding are separate methods
	static int[] readGrades(Scanner in, int n) {
		int[] grades = new int[n];
		for (int i = 0; i < n; i++) {
			grades[i] = in.nextInt();
		}
		return grades;
	}

	static double computeAverage(int[] grades) {
		int sum = 0;
		for (int n : grades) {
			sum += n;
		}
		return (double) sum / grades.length;
	}

	static String letterGrade(double avg) {
		if (avg >= 90) return "AA";
		if (avg >= 85) return "BA";
		if (avg >= 80) return "BB";
		if (avg >= 75) return "CB";
		if (avg >= 70) return "CC";
		if (avg >= 60) return "DC";
		if (avg >= 50) return "DD";
		return "FF";
	}

	// When to Use a Method?: a repeated formula moves into a single method
	static double average(int a, int b, int c) {
		return (a + b + c) / 3.0;
	}

	public static void main(String[] args) {
		// static and Calling Through an Object
		// inside main, directly:
		int result = add(5, 3);
		System.out.println(result);                                  // 8

		// Pass by Value
		int num = 5;
		increase(num);                                               // increase: 15
		System.out.println("main: " + num);                          // main: 5

		// Array Parameter: Code Tracing
		int[] a = {1, 2};
		int x = 1;
		modify(a, x);
		System.out.println(a[0] + " " + a[1] + " " + x);             // 50 2 1

		// The Math Class
		double root = Math.sqrt(16);
		double absValue = Math.abs(-17.2);
		double maximum = Math.max(3, 5);
		System.out.println(root);                                    // 4.0
		System.out.println(absValue);                                // 17.2
		System.out.println(maximum);                                 // 5.0
		System.out.println(Math.pow(2, 10));                         // 1024.0
		System.out.println(Math.round(2.6));                         // 3
		System.out.println(Math.min(-4, 7));                         // -4
		System.out.println(Math.max(3, 5));                          // 5

		// Local Variable and Name Clash (fixed versions)
		new LocalVariable().otherMethod();                           // 6
		new NameClash().method();                                    // 10 5

		// Lifetime Tracing
		int first = multiply(2, 3);
		{
			int second = multiply(first, 4);
			System.out.println(second);                              // 24
		}
		System.out.println(first + " " + callCount);                 // 6 2

		// Functional Abstraction
		System.out.println("Hello");                                 // Hello
		if (isPrime(17)) {
			System.out.println("17 is prime");                       // 17 is prime
		}

		// Decomposing a Problem (input: 70 85 90)
		Scanner in = new Scanner("70 85 90");
		int[] grades = readGrades(in, 3);
		double avg = computeAverage(grades);
		System.out.println("Average: " + avg + " -> " + letterGrade(avg));
		// Average: 81.66666666666667 -> BB
		in.close();

		// When to Use a Method?: first the repeated formula, then the method
		double avg1 = (70 + 80 + 90) / 3.0;
		System.out.println(avg1);                                    // 80.0
		double avg2 = (55 + 60 + 100) / 3.0;
		System.out.println(avg2);                                    // 71.66666666666667
		// if the formula changes, it has to be
		// fixed separately in every place
		System.out.println(average(70, 80, 90));                     // 80.0
		System.out.println(average(55, 60, 100));                    // 71.66666666666667

		// Naming Variables
		int studentCount = 40;  // a good name
		int b = 40;             // a meaningless name (on the slide: int a;)
		int age = 25;
		String name = "Ahmet";
		double average = 85.5;
		String bookTitle = "Les Miserables";
		System.out.println(studentCount + " " + b + " " + age + " " + name
				+ " " + average + " " + bookTitle);                  // 40 40 25 Ahmet 85.5 Les Miserables
	}
}

/* Expected output:
8
increase: 15
main: 5
50 2 1
4.0
17.2
5.0
1024.0
3
-4
5
6
10 5
24
6 2
Hello
17 is prime
Average: 81.66666666666667 -> BB
80.0
71.66666666666667
80.0
71.66666666666667
40 40 25 Ahmet 85.5 Les Miserables
*/
