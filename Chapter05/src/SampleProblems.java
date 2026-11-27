import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

// Sample problems: balanced brackets with a stack, tracing Deque operations,
// overwriting the same key in a TreeMap.
public class SampleProblems {

	// Sample Problems (3)
	static boolean isBalanced(String expr) {
		Deque<Character> stack = new ArrayDeque<>();
		for (char c : expr.toCharArray()) {
			if (c == '(' || c == '[') {
				stack.push(c);
			} else if (c == ')' || c == ']') {
				if (stack.isEmpty()) return false;
				char open = stack.pop();
				if (c == ')' && open != '(') return false;
				if (c == ']' && open != '[') return false;
			}
		}
		return stack.isEmpty();
	}

	// Sample Problems (4)
	static void dequeAndMap() {
		Deque<Integer> d = new ArrayDeque<>();
		d.offerLast(1);
		d.offerFirst(2);
		d.offerLast(3);
		d.push(4);
		System.out.println(d);                         // [4, 2, 1, 3]
		System.out.println(d.pollLast() + d.pop());    // 7
		System.out.println(d);                         // [2, 1]

		Map<String, Integer> m = new TreeMap<>();
		m.put("b", 1);
		m.put("a", 2);
		m.put("b", 3);
		Set<Integer> s = new TreeSet<>(m.values());
		s.add(2);
		System.out.println(m + " " + s + " " + m.size());  // {a=2, b=3} [2, 3] 2
	}

	public static void main(String[] args) {
		System.out.println(isBalanced("a[(b)+c]"));   // true
		System.out.println(isBalanced("([)]"));       // false
		System.out.println(isBalanced("(()"));        // false
		dequeAndMap();
	}
}

/* Expected output:
true
false
false
[4, 2, 1, 3]
7
[2, 1]
{a=2, b=3} [2, 3] 2
*/
