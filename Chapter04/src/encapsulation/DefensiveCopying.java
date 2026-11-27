package encapsulation;

// Defensive copying: the array is copied on entry and on exit; outside
// changes do not reach the inner array of ReportCard.
public class DefensiveCopying {

	static class ReportCard {
		private final int[] grades;
		public ReportCard(int[] grades) {
			this.grades = grades.clone(); // on entry
		}
		public int[] getGrades() {
			return grades.clone();        // on exit
		}
		// average() same as before
		public double average() {
			int t = 0;
			for (int n : grades) t += n;
			return (double) t / grades.length;
		}
	}

	public static void main(String[] args) {
		int[] arr = {70, 80, 90};
		ReportCard k = new ReportCard(arr);
		arr[0] = 0;
		k.getGrades()[1] = -100;
		System.out.println(k.average());   // 80.0
	}
}

/* Expected output:
80.0
*/
