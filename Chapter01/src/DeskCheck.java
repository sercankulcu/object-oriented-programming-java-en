// Desk check: sum of digits. Each iteration is printed as one row of the
// trace table (num = 472).
public class DeskCheck {
	public static void main(String[] args) {
		int num = 472, sum = 0;
		while (num > 0) {
			sum += num % 10;
			num /= 10;
			System.out.println("iteration: sum = " + sum + ", num = " + num);
		}
		// iteration: sum = 2, num = 47
		// iteration: sum = 9, num = 4
		// iteration: sum = 13, num = 0
		System.out.println(sum);  // 13
	}
}

/* Expected output:
iteration: sum = 2, num = 47
iteration: sum = 9, num = 4
iteration: sum = 13, num = 0
13
*/
