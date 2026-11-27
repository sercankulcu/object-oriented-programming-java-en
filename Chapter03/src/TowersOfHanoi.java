// Towers of Hanoi: moves n disks from the source to the target with a helper peg; 2^n - 1 moves.
public class TowersOfHanoi {
	static void solve(int n, char from,
					char to, char via) {
		if (n == 1) {   // one disk: move it
			System.out.println(n + ": " + from + "->" + to);
		} else {
			solve(n - 1, from, via, to);
			System.out.println(n + ": " + from + "->" + to);
			solve(n - 1, via, to, from);
		}
	}
	public static void main(String[] args) {
		solve(3, 'A', 'C', 'B');
		// 1: A->C
		// 2: A->B
		// 1: C->B
		// 3: A->C
		// 1: B->A
		// 2: B->C
		// 1: A->C
	}
}

/* Expected output:
1: A->C
2: A->B
1: C->B
3: A->C
1: B->A
2: B->C
1: A->C
*/
