package encapsulation;

// Immutable class: final class, final fields, no setter; plus returns
// a new Money and the old object does not change.
public class ImmutableMoney {

	public static final class Money {        // no subclasses
		private final long cents;     // assigned once
		private final String unit;
		public Money(long cents, String unit) {
			this.cents = cents;
			this.unit = unit;
		}
		public Money plus(Money other) {   // instead of a setter
			if (!unit.equals(other.unit))
				throw new IllegalArgumentException("Units differ");
			return new Money(cents + other.cents, unit);
		}
		@Override public String toString() {
			return cents / 100 + "."
					+ String.format("%02d", cents % 100) + " " + unit;
		}
	}

	public static void main(String[] args) {
		// in main:
		Money a = new Money(1250, "TL");
		a.plus(new Money(100, "TL"));  // result discarded
		Money b = a.plus(new Money(375, "TL"));
		System.out.println(a + " | " + b);   // 12.50 TL | 16.25 TL

		try {
			a.plus(new Money(100, "EUR"));
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());   // Units differ
		}
	}
}

/* Expected output:
12.50 TL | 16.25 TL
Units differ
*/
