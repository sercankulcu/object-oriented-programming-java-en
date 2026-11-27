package encapsulation;

// Leaked reference: the constructor shares the outside array and the
// getter shares the inner array; even with a final field the contents of
// the array can be corrupted from outside.
public class LeakedReference {

	static class ReportCard {
		private final int[] grades;
		public ReportCard(int[] grades) {
			this.grades = grades; // same array
		}
		public int[] getGrades() {
			return grades;        // inner array
		}
		public double average() {
			int t = 0;
			for (int n : grades) t += n;
			return (double) t / grades.length;
		}
	}

	public static void main(String[] args) {
		int[] arr = {70, 80, 90};
		ReportCard k = new ReportCard(arr);
		arr[0] = 0;                 // the outside array
		k.getGrades()[1] = -100;    // from the getter
		System.out.println(k.average());   // -3.3333333333333335
	}
}

/* Expected output:
-3.3333333333333335
*/
