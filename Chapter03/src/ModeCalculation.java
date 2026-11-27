import java.util.Arrays;
import java.util.Scanner;

// ModeCalculation: the array is sorted and consecutive equal elements are counted; the longest run is the mode.
// The inputs (7; 4 2 9 2 7 4 2) are read from a fixed string instead of the keyboard.
public class ModeCalculation {
	public static void main(String[] args) {
		Scanner scanner = new Scanner("7 4 2 9 2 7 4 2");
		int size = scanner.nextInt();
		int[] arr = new int[size];
		for (int i = 0; i < size; i++) {
			arr[i] = scanner.nextInt();
		}
		scanner.close();
		Arrays.sort(arr);

		// Mode: Step by Step
		int modeValue = arr[0];
		int modeCount = 1;
		int currentValue = arr[0];
		int currentCount = 1;
		for (int i = 1; i < size; i++) {
			if (arr[i] == arr[i - 1]) {
				currentCount++;
			} else {
				currentCount = 1;
				currentValue = arr[i];
			}
			if (currentCount > modeCount) {
				modeCount = currentCount;
				modeValue = currentValue;
			}
		}

		// Print the result
		System.out.println("Sorted elements: " + Arrays.toString(arr));   // Sorted elements: [2, 2, 2, 4, 4, 7, 9]
		System.out.print("Mode: " + modeValue);
		System.out.println(" (count: " + modeCount + ")");                // Mode: 2 (count: 3)
	}
}

/* Expected output:
Sorted elements: [2, 2, 2, 4, 4, 7, 9]
Mode: 2 (count: 3)
*/
