import java.util.ArrayList;
import java.util.List;

// Sample problem: finding the n-th Fibonacci number by collecting
// the numbers in a list.
public class Fibonacci {
	public static int fibonacci(int num) {
		List<Integer> list = new ArrayList<>();
		list.add(0);
		list.add(1);
		for (int i = 2; i < num + 1; i++) {
			list.add(list.get(i - 2) + list.get(i - 1));
		}
		return list.get(num);
	}
	public static void main(String[] args) {
		int result = fibonacci(10);
		System.out.println(result);   // 55
	}
}

/* Expected output:
55
*/
