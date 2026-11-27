// Example: ArrayExample. Declaring an array, assigning values, accessing elements and printing them in a loop.
public class ArrayExample {
	public static void main(String[] args) {
		// Declaring an array: an integer array with 5 elements
		int[] numbers = new int[5];
		// Assigning values to the elements of the array
		numbers[0] = 10;
		numbers[1] = 20;
		numbers[2] = 30;
		numbers[3] = 40;
		numbers[4] = 50;
		// Accessing the elements of the array
		System.out.println("first element: " + numbers[0]);   // first element: 10
		System.out.println("third element: " + numbers[2]);   // third element: 30
		// Printing all the elements of the array in a loop
		System.out.print("Elements: ");
		for (int i = 0; i < numbers.length; i++) {
			System.out.print(numbers[i] + " ");                // Elements: 10 20 30 40 50
		}
		System.out.println();
	}
}

/* Expected output:
first element: 10
third element: 30
Elements: 10 20 30 40 50 
*/
