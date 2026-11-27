import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

// Sample problem: removing duplicates with a LinkedHashSet while
// keeping the order of first appearance.
public class Dedup {
	static List<String> dedup(List<String> input) {
		Set<String> seen = new LinkedHashSet<>(input);
		return new ArrayList<>(seen);
	}

	public static void main(String[] args) {
		List<String> l = Arrays.asList("b", "a", "b", "c", "a");
		System.out.println(dedup(l));   // [b, a, c]
	}
}

/* Expected output:
[b, a, c]
*/
