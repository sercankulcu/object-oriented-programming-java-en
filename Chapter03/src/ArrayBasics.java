import java.util.Arrays;

// Arrays: declaring, initial values, access and length, for-each, array references,
// java.util.Arrays, memory, two-dimensional and ragged arrays.
public class ArrayBasics {

	// Why Arrays?: a single name instead of separate variables, numbered cells
	static void whyArrays() {
		int grade1 = 70;
		int grade2 = 85;
		int grade3 = 90;
		// ... up to grade50
		int sum = grade1 + grade2 + grade3 /* + ... */;
		System.out.println(sum);                               // 245

		int[] grades = new int[50];
		// ... the grades are filled in
		grades[0] = 70; grades[1] = 85; grades[2] = 90;
		sum = 0;
		for (int i = 0; i < grades.length; i++) {
			sum += grades[i];
		}
		System.out.println(sum);                               // 245
	}

	// Declaring an Array: Type[] arrayName = new Type[arraySize];
	static void declaringArrays() {
		int[] numbers = new int[5];      // 5 integers
		double[] readings = new double[100]; // 100 decimals
		String[] names = new String[30];
		int n = 12;
		char[] letters = new char[n];     // the size comes from a variable
		int arr2[] = new int[3];         // C style, valid but not recommended
		System.out.println(numbers.length + " " + readings.length + " " + names.length
				+ " " + letters.length + " " + arr2.length);   // 5 100 30 12 3
		System.out.println(numbers[0] + " " + readings[0] + " " + names[0]);   // 0 0.0 null
	}

	// Access and length
	static void accessAndLength() {
		int[] numbers = {10, 20, 30, 40, 50};
		int first = numbers[0];    // gets the first element
		int second = numbers[1];   // gets the second element
		int arraySize = numbers.length; // 5
		System.out.println(first + " " + second
				+ " " + arraySize);                            // 10 20 5
		numbers[1] = 25;               // write
		int last = numbers[numbers.length - 1]; // 50
		System.out.println(numbers[1] + " " + last);           // 25 50
	}

	// Initial Values
	static void initialValues() {
		int[] numbers = {10, 20, 30, 40, 50};      // with 5 elements
		int[] n = {1, 2, 3, 4, 5};   // there are 5 values, so n is an array of 5 elements
		int[] m = new int[]{1, 2, 3}; // long form: can be used anywhere
		String[] days = {"Mon", "Tue", "Çar"};
		char[] vowels = {'a', 'e', 'ı', 'i', 'o', 'ö', 'u', 'ü'};
		System.out.println(numbers.length + " " + n.length + " " + m.length
				+ " " + days.length + " " + vowels.length);    // 5 5 3 3 8
	}

	// The for-each Loop
	static void forEach() {
		int[] grades = {70, 85, 90};
		// Classic for: we have the index
		for (int i = 0; i < grades.length; i++) {
			System.out.println(i + ". grade: " + grades[i]);   // 0. grade: 70 / 1. grade: 85 / 2. grade: 90
		}
		// for-each: only the values
		int sum = 0;
		for (int grade : grades) {
			sum += grade;
		}
		System.out.println("Sum: " + sum);                     // Sum: 245
	}

	// for-each: Code Tracing. The loop variable is a copy; p = 0 does not change the array
	static void forEachTrace() {
		int[] scores = {60, 75, 95};
		int sum = 0;
		for (int p : scores) {
			sum += p;
		}
		System.out.println("Sum: " + sum);                     // Sum: 230
		for (int p : scores) {
			p = 0;
		}
		System.out.println(scores[0] + " " + scores[2]);       // 60 95
	}

	// Temperature Conversion: Array and for-each
	static void temperatureArray() {
		double[] celsiusValues = {-40, 0, 25, 100};
		for (double celsius : celsiusValues) {
			double fahrenheit = (celsius * 1.8) + 32;
			double kelvin = celsius + 273.15;
			System.out.println(celsius + " °C = " + fahrenheit
					+ " °F = " + kelvin + " K");
		}
		// -40.0 °C = -40.0 °F = 233.14999999999998 K
		// 0.0 °C = 32.0 °F = 273.15 K
		// 25.0 °C = 77.0 °F = 298.15 K
		// 100.0 °C = 212.0 °F = 373.15 K
	}

	// Array References
	static void arrayReferences() {
		int[] a = {1, 2, 3};
		int[] b = a;         // not a copy!
		b[0] = 99;
		System.out.println(a[0]);                              // 99
		int[] c = a.clone(); // a real copy
		c[1] = 77;
		System.out.println(a[1] + " " + c[1]);                 // 2 77
		System.out.println(a == b);                            // true
		System.out.println(a == c);                            // false
	}

	// The java.util.Arrays Class
	static void arraysClass() {
		int[] arr = {5, 3, 8, 1};
		System.out.println(Arrays.toString(arr));              // [5, 3, 8, 1]
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));              // [1, 3, 5, 8]
		int[] copy = Arrays.copyOf(arr, 6);
		System.out.println(Arrays.toString(copy));             // [1, 3, 5, 8, 0, 0]
		int[] filled = new int[4];
		Arrays.fill(filled, 7);
		System.out.println(Arrays.toString(filled));           // [7, 7, 7, 7]
		int[] x = {1, 2};
		int[] y = {1, 2};
		System.out.println((x == y) + " " + Arrays.equals(x, y));   // false true
		System.out.println(Arrays.binarySearch(arr, 5));       // 2
	}

	// Where Are Arrays in Memory?
	static void memory() {
		String[] plates = {"", "Adana", "Adıyaman", "Afyon"};
		System.out.println(plates[1]);                         // Adana
		int[] dynamicArr = new int[10]; // space is allocated on the heap
		System.out.println(dynamicArr.length);                 // 10
		dynamicArr = null; // reference cut
		System.out.println(dynamicArr == null);                // true
	}

	// Two-Dimensional Arrays (Matrices)
	static void twoDimensional() {
		int[][] matrix = new int[3][3]; // a matrix of size 3x3
		matrix[1][2] = 6;  // row 2, column 3
		System.out.println(Arrays.deepToString(matrix));       // [[0, 0, 0], [0, 0, 6], [0, 0, 0]]
	}

	// Initial Values and Arrays of Arrays
	static void arrayOfArrays() {
		int[][] matrix = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9} };
		System.out.println(matrix.length + " "
				+ matrix[0].length + " " + matrix[1][2]);      // 3 3 6
	}

	// Ragged Arrays
	static void raggedArrays() {
		int[][] triangle = new int[3][];
		for (int i = 0; i < triangle.length; i++) {
			triangle[i] = new int[i + 1];
		}
		System.out.println(triangle[0].length + " " + triangle[1].length
				+ " " + triangle[2].length);                   // 1 2 3
		int[][] table = {{1, 2}, {3, 4, 5}};
		for (int[] row : table) {
			for (int x : row) {
				System.out.print(x + " ");
			}
			System.out.println();
		}
		// 1 2
		// 3 4 5
	}

	// Ragged Array: Code Tracing (Pascal's triangle)
	static void raggedTrace() {
		int[][] p = new int[4][];
		for (int i = 0; i < p.length; i++) {
			p[i] = new int[i + 1];
			p[i][0] = 1;
			p[i][i] = 1;
			for (int j = 1; j < i; j++) {
				p[i][j] = p[i - 1][j - 1] + p[i - 1][j];
			}
		}
		System.out.println(Arrays.toString(p[3]));             // [1, 3, 3, 1]
	}

	// Three and More Dimensions
	static void threeDimensions() {
		// a three-dimensional array of size 3x3x3
		int[][][] arr3d = new int[3][3][3];
		arr3d[1][2][0] = 16; // layer 1, row 2, column 0
		System.out.println(arr3d[1][2][0]);                    // 16
	}

	public static void main(String[] args) {
		whyArrays();
		declaringArrays();
		accessAndLength();
		initialValues();
		forEach();
		forEachTrace();
		temperatureArray();
		arrayReferences();
		arraysClass();
		memory();
		twoDimensional();
		arrayOfArrays();
		raggedArrays();
		raggedTrace();
		threeDimensions();
	}
}

/* Expected output:
245
245
5 100 30 12 3
0 0.0 null
10 20 5
25 50
5 5 3 3 8
0. grade: 70
1. grade: 85
2. grade: 90
Sum: 245
Sum: 230
60 95
-40.0 °C = -40.0 °F = 233.14999999999998 K
0.0 °C = 32.0 °F = 273.15 K
25.0 °C = 77.0 °F = 298.15 K
100.0 °C = 212.0 °F = 373.15 K
99
2 77
true
false
[5, 3, 8, 1]
[1, 3, 5, 8]
[1, 3, 5, 8, 0, 0]
[7, 7, 7, 7]
false true
2
Adana
10
true
[[0, 0, 0], [0, 0, 6], [0, 0, 0]]
3 3 6
1 2 3
1 2 
3 4 5 
[1, 3, 3, 1]
16
*/
