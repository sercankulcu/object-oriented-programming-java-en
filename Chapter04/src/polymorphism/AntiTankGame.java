package polymorphism;

import java.awt.Color;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

// Example: the anti-tank game (a model that opens no window). The game loop knows only
// the AntiTank type; fire() chooses which shell to produce by the object (dynamic binding).
public class AntiTankGame {

	static class Shell {
		Rectangle shellPos;
		Color color;
		Shell(int x, int y, int width, int height, Color color) {
			shellPos = new Rectangle(x, y, width, height);
			this.color = color;
		}
		@Override public String toString() {
			return getClass().getSimpleName() + ", height " + shellPos.height;
		}
	}

	static class Shell37mm extends Shell {
		Shell37mm(int x, int y) { super(x, y, 6, 30, Color.ORANGE); }
	}

	static class Shell57mm extends Shell {
		Shell57mm(int x, int y) { super(x, y, 8, 40, Color.RED); }
	}

	abstract static class AntiTank {
		int x, y;
		Color color;
		AntiTank(int x, int y, Color color) {
			this.x = x;
			this.y = y;
			this.color = color;
		}
		abstract Shell fire();
	}

	static class AntiTankJavelin extends AntiTank {
		AntiTankJavelin(int x, int y) { super(x, y, Color.GREEN); }
		@Override Shell fire() { return new Shell37mm(x, y); }
	}

	static class AntiTankTow2A extends AntiTank {
		AntiTankTow2A(int x, int y) { super(x, y, Color.BLUE); }
		@Override Shell fire() { return new Shell57mm(x, y); }
	}

	public static void main(String[] args) {
		int x = 100, y = 540;
		List<Shell> shells = new ArrayList<>();
		AntiTank weapon = new AntiTankJavelin(x, y);
		for (int score = 0; score <= 20; score += 10) {
			// which shell? depends on the object (dynamic binding)
			shells.add(weapon.fire());
			// if the score is a multiple of 10 the gun type changes
			if (score == 10 && weapon instanceof AntiTankJavelin) {
				weapon = new AntiTankTow2A(weapon.x, weapon.y);
			}
		}
		System.out.println(shells);   // [Shell37mm, height 30, Shell37mm, height 30, Shell57mm, height 40]

		// Test output
		weapon = new AntiTankJavelin(x, y);
		Shell t1 = weapon.fire();   // Javelin
		System.out.println(t1);     // Shell37mm, height 30
		weapon = new AntiTankTow2A(100, 540);
		Shell t2 = weapon.fire();
		System.out.println(t2);     // Shell57mm, height 40
	}
}

/* Expected output:
[Shell37mm, height 30, Shell37mm, height 30, Shell57mm, height 40]
Shell37mm, height 30
Shell57mm, height 40
*/
