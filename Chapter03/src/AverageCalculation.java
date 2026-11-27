import java.util.Scanner;

// Reading an Array from the User and Average Step by Step: the size and elements are read, the average is found.
// The inputs (4; 7 3 9 5) are read from a fixed string instead of the keyboard.
public class AverageCalculation {
	public static void main(String[] args) {
		// Get the size of the array from the user
		Scanner scanner = new Scanner("4 7 3 9 5");
		System.out.print("enter size: ");
		int size = scanner.nextInt();
		// Get the elements from the user and build the array
		double[] arr = new double[size];
		for (int i = 0; i < size; i++) {
			System.out.print((i + 1) + ". element: ");
			arr[i] = scanner.nextDouble();
		}
		// ... calculations with the array (Average Step by Step)
		double sum = 0;
		for (int i = 0; i < size; i++) {
			sum += arr[i];
		}
		double mean = sum / size;
		System.out.print("Elements: ");
		for (int i = 0; i < size; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();                                  // ... Elements: 7.0 3.0 9.0 5.0
		System.out.println("Mean: " + mean);                   // Mean: 6.0
		scanner.close();
	}
}

/* Expected output:
enter size: 1. element: 2. element: 3. element: 4. element: Elements: 7.0 3.0 9.0 5.0 
Mean: 6.0
*/
