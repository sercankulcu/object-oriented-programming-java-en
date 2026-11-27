import java.util.Random;

// Deterministic tests: if the Random is passed in from outside, the same seed always produces the same rolls.
public class Die {
	private final Random random;

	public Die(Random random) {       // injected
		this.random = random;
	}

	public int roll() {
		return random.nextInt(6) + 1;
	}

	public static void main(String[] args) {
		Die die = new Die(new Random(42));
		for (int i = 0; i < 5; i++) {
			System.out.print(die.roll() + " ");
		}
		System.out.println();   // 3 4 1 3 1
	}
}

/* Expected output:
3 4 1 3 1
*/
