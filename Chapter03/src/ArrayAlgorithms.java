import java.util.Arrays;

// Array algorithms: linear search, binary search, matching, selection sort and bubble
// sort, reversing an array.
public class ArrayAlgorithms {

	// Linear Search
	static boolean linearSearch(int[] arr, int target) {
		for (int element : arr) {
			if (element == target) {
				return true;
			}
		}
		return false;
	}

	// Binary Search: the array must be sorted; the search space halves at every step
	static int binarySearch(int[] arr, int target) {
		int lo = 0, hi = arr.length - 1;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;
			if (arr[mid] == target) {
				return mid;          // found
			} else if (target < arr[mid]) {
				hi = mid - 1;        // left half
			} else {
				lo = mid + 1;        // right half
			}
		}
		return -1;                   // search space exhausted
	}

	// Matching: every pair is compared, n x m comparisons
	static void match(int[] arr1, int[] arr2) {
		for (int element1 : arr1) {
			for (int element2 : arr2) {
				if (element1 == element2) {
					System.out.println("Match: " + element1);
				}
			}
		}
	}

	// Selection Sort
	static void selectionSort(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {
			int minIdx = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[minIdx]) {
					minIdx = j;
				}
			}
			int tmp = arr[minIdx];
			arr[minIdx] = arr[i];
			arr[i] = tmp;
		}
	}

	// Selection Sort Step by Step: the same method, prints the array at the end of every pass
	static class Trace {
		static void selectionSort(int[] arr) {
			for (int i = 0; i < arr.length - 1; i++) {
				int minIdx = i;
				for (int j = i + 1; j < arr.length; j++) {
					if (arr[j] < arr[minIdx]) {
						minIdx = j;
					}
				}
				int tmp = arr[minIdx];
				arr[minIdx] = arr[i];
				arr[i] = tmp;
				System.out.println("i=" + i + ": "
						+ Arrays.toString(arr));
			}
		}
	}

	// Bubble Sort
	static void bubbleSort(int[] arr) {
		int n = arr.length;
		for (int pass = 0; pass < n - 1; pass++) {
			boolean swapped = false;
			for (int j = 0; j < n - 1 - pass; j++) {
				if (arr[j] > arr[j + 1]) {  // wrong order
					int tmp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = tmp;
					swapped = true;
				}
			}
			System.out.println(Arrays.toString(arr));
			if (!swapped) break;  // no swap: sorted
		}
	}

	// Reversing an Array
	static void reverse(int[] arr) {
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			// Swap the start and end elements
			int tmp = arr[left];
			arr[left] = arr[right];
			arr[right] = tmp;
			// Increase the start index, decrease the end index
			left++;
			right--;
		}
	}

	public static void main(String[] args) {
		// Linear Search
		// inside main:
		int[] arr = {10, 20, 30, 40, 50};
		boolean result = linearSearch(arr, 30);
		System.out.println(result);                            // true

		// The Cost of Linear Search
		// Searching for a particular element in an array
		int key = 30;
		boolean found = false;
		for (int element : arr) {
			if (element == key) {
				found = true;
				break;
			}
		} // This operation has O(n) complexity.
		System.out.println(found);                             // true

		// Binary Search
		int[] sorted = {3, 9, 14, 27, 42, 48, 55, 61, 70};
		System.out.println(binarySearch(sorted, 48));          // 5
		System.out.println(binarySearch(sorted, 50));          // -1

		// Matching
		match(new int[]{3, 7, 1}, new int[]{5, 1, 3, 8});
		// Match: 3
		// Match: 1

		// Selection Sort
		int[] d1 = {64, 25, 12, 22, 11};
		selectionSort(d1);
		System.out.println(Arrays.toString(d1));               // [11, 12, 22, 25, 64]

		// Selection Sort Step by Step
		int[] d2 = {64, 25, 12, 22, 11};
		Trace.selectionSort(d2);
		// i=0: [11, 25, 12, 22, 64]
		// i=1: [11, 12, 25, 22, 64]
		// i=2: [11, 12, 22, 25, 64]
		// i=3: [11, 12, 22, 25, 64]

		// Bubble Sort
		bubbleSort(new int[]{64, 25, 12, 22, 11, 36, 48});
		// [25, 12, 22, 11, 36, 48, 64]
		// [12, 22, 11, 25, 36, 48, 64]
		// [12, 11, 22, 25, 36, 48, 64]
		// [11, 12, 22, 25, 36, 48, 64]
		// [11, 12, 22, 25, 36, 48, 64]

		// Reversing an Array
		int[] t1 = {1, 2, 3, 4, 5};
		reverse(t1);
		System.out.println(Arrays.toString(t1));               // [5, 4, 3, 2, 1]
		int[] t2 = {1, 2, 3, 4};
		reverse(t2);
		System.out.println(Arrays.toString(t2));               // [4, 3, 2, 1]
	}
}

/* Expected output:
true
true
5
-1
Match: 3
Match: 1
[11, 12, 22, 25, 64]
i=0: [11, 25, 12, 22, 64]
i=1: [11, 12, 25, 22, 64]
i=2: [11, 12, 22, 25, 64]
i=3: [11, 12, 22, 25, 64]
[25, 12, 22, 11, 36, 48, 64]
[12, 22, 11, 25, 36, 48, 64]
[12, 11, 22, 25, 36, 48, 64]
[11, 12, 22, 25, 36, 48, 64]
[11, 12, 22, 25, 36, 48, 64]
[5, 4, 3, 2, 1]
[4, 3, 2, 1]
*/
