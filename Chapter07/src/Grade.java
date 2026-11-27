// Boundary values: the limits of the letter-grade ranges (0, 49/50, 59/60, 89/90, 100)
// are where tests catch the most bugs.
public class Grade {
	public static String letterGrade(int score) {
		if (score < 0 || score > 100) {
			throw new IllegalArgumentException("Invalid score: " + score);
		}
		if (score >= 90) return "AA";
		if (score >= 80) return "BA";
		if (score >= 70) return "BB";
		if (score >= 60) return "CB";
		if (score >= 50) return "CC";
		return "FF";
	}

	public static void main(String[] args) {
		System.out.println(letterGrade(49) + " " + letterGrade(50) + " " + letterGrade(90));   // FF CC AA
		try {
			letterGrade(101);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());   // Invalid score: 101
		}
	}
}

/* Expected output:
FF CC AA
Invalid score: 101
*/
