import java.util.Scanner;

// for, while, do-while, nested loops, break, continue and labeled break.
// The do-while tracing example reads from a fixed string instead of the keyboard.
public class Loops {

	// Summing Numbers (for)
	static void forSum() {
		int sum = 0;
		for (int count = 1; count <= 10; count++) {
			sum += count;
		}
		System.out.println("Sum: " + sum);                     // Sum: 55
	}

	// The while Loop: general pattern
	static void whilePattern() {
		int i = 0;
		while (i < 5) {
			// statements in the loop
			i++;
		}
		System.out.println("after while i = " + i);            // after while i = 5
	}

	// Comparing for and while
	static void whileSum() {
		int sum = 0;
		int count = 1;
		while (count <= 10) {
			sum += count;
			count++;
		}
		System.out.println("Sum: " + sum);                     // Sum: 55
	}

	// Computing a Factorial (while)
	static void factorialWhile() {
		int n = 5;
		int factorial = 1;
		int count = 1;
		while (count <= n) {
			factorial *= count;
			count++;
		}
		System.out.println(n + " factorial: " + factorial);    // 5 factorial: 120
	}

	// The do-while Loop: general pattern
	static void doWhilePattern() {
		int i = 0;
		do {
			// statements in the loop
			i++;
		} while (i < 5);
		System.out.println("after do-while i = " + i);         // after do-while i = 5
	}

	// do-while: Input Validation Tracing (input: 12 -3 4)
	static void doWhileTrace(String inputs) {
		Scanner input = new Scanner(inputs);
		int num;
		do {
			System.out.print("Enter a number (1-10): ");
			num = input.nextInt();
		} while (num < 1 || num > 10);
		System.out.println("Accepted number: " + num);
		// Enter a number (1-10): (three times) Accepted number: 4
		input.close();
	}

	// The Difference Between while and do-while
	static void whileVsDoWhile() {
		int i = 10;
		while (i < 5) {
			System.out.println("while: " + i);
			i++;
		}
		int j = 10;
		do {
			System.out.println("do-while: " + j);              // do-while: 10
			j++;
		} while (j < 5);
		System.out.println("i = " + i + ", j = " + j);         // i = 10, j = 11
	}

	// Nested Loops: general pattern
	static void nestedPattern() {
		int rounds = 0;
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 2; j++) {
				// nested loop body
				rounds++;
			}
		}
		System.out.println("body ran " + rounds + " times");   // body ran 6 times
	}

	// How Nested Loops Work
	static void nestedWorking() {
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 2; j++) {
				System.out.println("i = " + i + ", j = " + j);
			}
		}
		// i = 1, j = 1 / i = 1, j = 2 / i = 2, j = 1 / i = 2, j = 2 / i = 3, j = 1 / i = 3, j = 2
	}

	// Example: Star Pattern
	static void starPattern() {
		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		// *
		// * *
		// * * *
		// * * * *
	}

	// Place Values: What Is the Output?
	static void placeValues() {
		for (int tens = 0; tens <= 4; tens++) {
			for (int ones = 1; ones <= 9; ones++) {
				int num = tens * 10 + ones;
				System.out.println("Tens digit: " + tens
						+ ", ones digit: " + ones + " --> " + num);
			}
		}
		// Tens digit: 0, ones digit: 1 --> 1
		// ...
		// Tens digit: 4, ones digit: 9 --> 49
	}

	// Multiplication Table
	static void multiplicationTable() {
		for (int i = 1; i <= 10; i++) {
			for (int j = 1; j <= 10; j++) {
				int product = i * j;
				System.out.print(i + "x" + j + "=" + product + "\t");
			}
			System.out.println(); // new line
		}
		// 1x1=1	1x2=2	1x3=3 ...
		// 10x1=10	10x2=20 ...
	}

	// break in Loops
	static void breakInLoop() {
		for (int i = 1; i <= 10; i++) {
			if (i == 5) {
				break;
			}
			System.out.println("Loop step: " + i);            // Loop step: 1 ... 4
		}
		System.out.println("Left the loop.");                  // Left the loop.
	}

	// continue in Loops
	static void continueInLoop() {
		for (int i = 1; i <= 10; i++) {
			if (i % 2 == 0) {
				continue;
			}
			System.out.println("Odd number: " + i);            // Odd number: 1, 3, 5, 7, 9
		}
	}

	// break in Nested Loops: only the inner loop is broken
	static void breakInNestedLoops() {
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 3; j++) {
				if (j == 2) {
					break;
				}
				System.out.println(i + " " + j);               // 1 1 / 2 1 / 3 1
			}
		}
	}

	// Labeled break: Code Tracing
	static void labeledBreak() {
		outer:
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 3; j++) {
				if (i * j == 4) {
					break outer;
				}
				System.out.println(i + " x " + j);             // 1 x 1 / 1 x 2 / 1 x 3 / 2 x 1
			}
		}
		System.out.println("done");                            // done
	}

	public static void main(String[] args) {
		forSum();
		whilePattern();
		whileSum();
		factorialWhile();
		doWhilePattern();
		doWhileTrace("12 -3 4");
		whileVsDoWhile();
		nestedPattern();
		nestedWorking();
		starPattern();
		placeValues();
		multiplicationTable();
		breakInLoop();
		continueInLoop();
		breakInNestedLoops();
		labeledBreak();
	}
}

/* Expected output:
Sum: 55
after while i = 5
Sum: 55
5 factorial: 120
after do-while i = 5
Enter a number (1-10): Enter a number (1-10): Enter a number (1-10): Accepted number: 4
do-while: 10
i = 10, j = 11
body ran 6 times
i = 1, j = 1
i = 1, j = 2
i = 2, j = 1
i = 2, j = 2
i = 3, j = 1
i = 3, j = 2
* 
* * 
* * * 
* * * * 
Tens digit: 0, ones digit: 1 --> 1
Tens digit: 0, ones digit: 2 --> 2
Tens digit: 0, ones digit: 3 --> 3
Tens digit: 0, ones digit: 4 --> 4
Tens digit: 0, ones digit: 5 --> 5
Tens digit: 0, ones digit: 6 --> 6
Tens digit: 0, ones digit: 7 --> 7
Tens digit: 0, ones digit: 8 --> 8
Tens digit: 0, ones digit: 9 --> 9
Tens digit: 1, ones digit: 1 --> 11
Tens digit: 1, ones digit: 2 --> 12
Tens digit: 1, ones digit: 3 --> 13
Tens digit: 1, ones digit: 4 --> 14
Tens digit: 1, ones digit: 5 --> 15
Tens digit: 1, ones digit: 6 --> 16
Tens digit: 1, ones digit: 7 --> 17
Tens digit: 1, ones digit: 8 --> 18
Tens digit: 1, ones digit: 9 --> 19
Tens digit: 2, ones digit: 1 --> 21
Tens digit: 2, ones digit: 2 --> 22
Tens digit: 2, ones digit: 3 --> 23
Tens digit: 2, ones digit: 4 --> 24
Tens digit: 2, ones digit: 5 --> 25
Tens digit: 2, ones digit: 6 --> 26
Tens digit: 2, ones digit: 7 --> 27
Tens digit: 2, ones digit: 8 --> 28
Tens digit: 2, ones digit: 9 --> 29
Tens digit: 3, ones digit: 1 --> 31
Tens digit: 3, ones digit: 2 --> 32
Tens digit: 3, ones digit: 3 --> 33
Tens digit: 3, ones digit: 4 --> 34
Tens digit: 3, ones digit: 5 --> 35
Tens digit: 3, ones digit: 6 --> 36
Tens digit: 3, ones digit: 7 --> 37
Tens digit: 3, ones digit: 8 --> 38
Tens digit: 3, ones digit: 9 --> 39
Tens digit: 4, ones digit: 1 --> 41
Tens digit: 4, ones digit: 2 --> 42
Tens digit: 4, ones digit: 3 --> 43
Tens digit: 4, ones digit: 4 --> 44
Tens digit: 4, ones digit: 5 --> 45
Tens digit: 4, ones digit: 6 --> 46
Tens digit: 4, ones digit: 7 --> 47
Tens digit: 4, ones digit: 8 --> 48
Tens digit: 4, ones digit: 9 --> 49
1x1=1	1x2=2	1x3=3	1x4=4	1x5=5	1x6=6	1x7=7	1x8=8	1x9=9	1x10=10	
2x1=2	2x2=4	2x3=6	2x4=8	2x5=10	2x6=12	2x7=14	2x8=16	2x9=18	2x10=20	
3x1=3	3x2=6	3x3=9	3x4=12	3x5=15	3x6=18	3x7=21	3x8=24	3x9=27	3x10=30	
4x1=4	4x2=8	4x3=12	4x4=16	4x5=20	4x6=24	4x7=28	4x8=32	4x9=36	4x10=40	
5x1=5	5x2=10	5x3=15	5x4=20	5x5=25	5x6=30	5x7=35	5x8=40	5x9=45	5x10=50	
6x1=6	6x2=12	6x3=18	6x4=24	6x5=30	6x6=36	6x7=42	6x8=48	6x9=54	6x10=60	
7x1=7	7x2=14	7x3=21	7x4=28	7x5=35	7x6=42	7x7=49	7x8=56	7x9=63	7x10=70	
8x1=8	8x2=16	8x3=24	8x4=32	8x5=40	8x6=48	8x7=56	8x8=64	8x9=72	8x10=80	
9x1=9	9x2=18	9x3=27	9x4=36	9x5=45	9x6=54	9x7=63	9x8=72	9x9=81	9x10=90	
10x1=10	10x2=20	10x3=30	10x4=40	10x5=50	10x6=60	10x7=70	10x8=80	10x9=90	10x10=100	
Loop step: 1
Loop step: 2
Loop step: 3
Loop step: 4
Left the loop.
Odd number: 1
Odd number: 3
Odd number: 5
Odd number: 7
Odd number: 9
1 1
2 1
3 1
1 x 1
1 x 2
1 x 3
2 x 1
done
*/
