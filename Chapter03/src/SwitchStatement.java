// switch-case: finding the season, fall-through when break is forgotten, switch with char and String,
// switch rules (compile errors in comments) and the Java 14+ switch expression.
public class SwitchStatement {

	// The switch-case Structure: general pattern, a concrete int instead of the variable
	static void generalPattern(int variable) {
		switch (variable) {  // value being checked
			case 1:          // one value per case
				System.out.println("Statements 1");
				break;
			case 2:
				System.out.println("Statements 2");
				break;
			default:         // if nothing matches
				System.out.println("Default statements");
		}
	}

	// Example: Finding the Season
	static void findSeason() {
		int month = 4;
		String season;
		switch (month) {
			case 3: case 4: case 5:
				season = "Spring";
				break;
			case 6: case 7: case 8:
				season = "Summer";
				break;
			case 9: case 10: case 11:
				season = "Autumn";
				break;
			case 12: case 1: case 2:
				season = "Winter";
				break;
			default:
				season = "Unknown";
		}
		System.out.println(month + ": " + season);             // 4: Spring
	}

	// When break Is Forgotten: Fall-Through (the fallthrough warning is deliberate)
	@SuppressWarnings("fallthrough")
	static void fallThrough() {
		int day = 2;
		switch (day) {
			case 1:
				System.out.println("Monday");
			case 2:
				System.out.println("Tuesday");                // Tuesday
			case 3:
				System.out.println("Wednesday");              // Wednesday
				break;
			default:
				System.out.println("Other day");
		}
		System.out.println("switch done");                     // switch done
	}

	// switch: char
	static void charSwitch() {
		int a = 12, b = 4;
		char op = '*';
		int result;
		switch (op) {
			case '+':  result = a + b;  break;
			case '-':  result = a - b;  break;
			case '*':  result = a * b;  break;
			case '/':  result = a / b;  break;
			default:
				System.out.println("Bad operator");
				result = 0;
		}
		System.out.println(a + " " + op + " " + b
				+ " = " + result);                             // 12 * 4 = 48
	}

	// switch: String
	static void stringSwitch() {
		String command = "stop";
		switch (command) {
			case "start":
				System.out.println("Engine started");
				break;
			case "stop":
				System.out.println("Engine stopped");          // Engine stopped
				break;
			default:
				System.out.println("Unknown command");
		}
	}

	// switch Rules: none of the three examples compiles
	static void switchRules() {
		double d = 2.5;
		// switch (d) { ... }
		// compile error: selector type double is not allowed
		int a = 1;
		int b = 2;
		// switch (a) { case b: break; }
		// compile error: constant expression required
		// switch (a) { case 1: break; case 1: break; }
		// compile error: duplicate case label

		// Fixed versions: the selector is int, the labels are constant and different
		final int B = 2;
		switch ((int) d) {
			case 1: break;
			case B: System.out.println("(int) d = " + (int) d); break;   // (int) d = 2
		}
		switch (a) {
			case 1: System.out.println("a = " + a); break;               // a = 1
			case 2: break;
		}
		System.out.println("b = " + b);                                  // b = 2
	}

	// The New switch (Java 14+)
	static void newSwitch() {
		int month = 11;
		String season = switch (month) {
			case 3, 4, 5 -> "Spring";
			case 6, 7, 8 -> "Summer";
			case 9, 10, 11 -> "Autumn";
			case 12, 1, 2 -> "Winter";
			default -> "Unknown";
		};
		System.out.println(season);                            // Autumn
	}

	public static void main(String[] args) {
		generalPattern(2);                                     // Statements 2
		generalPattern(9);                                     // Default statements
		findSeason();
		fallThrough();
		charSwitch();
		stringSwitch();
		switchRules();
		newSwitch();
	}
}

/* Expected output:
Statements 2
Default statements
4: Spring
Tuesday
Wednesday
switch done
12 * 4 = 48
Engine stopped
(int) d = 2
a = 1
b = 2
Autumn
*/
