import java.util.Arrays;
import java.util.Scanner;

// MedianCalculation: the array is sorted; with an odd number of elements the middle one is taken,
// with an even number the average of the two middle ones. The inputs are read from fixed strings.
public class MedianCalculation {

	static void run(String input) {
		// size and array are read as in AverageCalculation
		Scanner scanner = new Scanner(input);
		int size = scanner.nextInt();
		double[] arr = new double[size];
		for (int i = 0; i < size; i++) {
			arr[i] = scanner.nextDouble();
		}
		scanner.close();

		Arrays.sort(arr); // Sort the array
		System.out.print("Sorted elements:");
		for (double d : arr) {
			System.out.print(" " + d);
		}
		System.out.println();
		double median;
		if (size % 2 == 0) { // Even number of elements
			int mid1 = size / 2 - 1;
			int mid2 = size / 2;
			median = (arr[mid1] + arr[mid2]) / 2;
		} else { // Odd number of elements
			median = arr[size / 2];
		}
		System.out.println("Median: " + median);
	}

	public static void main(String[] args) {
		run("5 7 3 9 5 1");   // entered: 7 3 9 5 1
		// Sorted elements: 1.0 3.0 5.0 7.0 9.0
		// Median: 5.0
		run("4 7 3 9 5");     // even number of elements
		// Sorted elements: 3.0 5.0 7.0 9.0
		// Median: 6.0
	}
}

/* Expected output:
Sorted elements: 1.0 3.0 5.0 7.0 9.0
Median: 5.0
Sorted elements: 3.0 5.0 7.0 9.0
Median: 6.0
*/
