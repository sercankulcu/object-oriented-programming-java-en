package objectsclasses;

// enum (enumeration type): a fixed set of values; the values(),
// valueOf() and ordinal() methods.
public class DayTest {

	enum Weekday {
		MONDAY, TUESDAY, WEDNESDAY, THURSDAY,
		FRIDAY, SATURDAY, SUNDAY
	}

	public static void main(String[] args) {
		Weekday[] allDays = Weekday.values();
		Weekday thu = Weekday.valueOf("THURSDAY");
		System.out.println(allDays.length + " days");            // 7 days
		System.out.println(thu + " " + thu.ordinal());           // THURSDAY 3
		for (Weekday day : allDays) {
			boolean weekend = day == Weekday.SATURDAY
					|| day == Weekday.SUNDAY;
			if (weekend) {
				System.out.println(day + ": weekend");
			}
		}
		// SATURDAY: weekend
		// SUNDAY: weekend
	}
}

/* Expected output:
7 days
THURSDAY 3
SATURDAY: weekend
SUNDAY: weekend
*/
