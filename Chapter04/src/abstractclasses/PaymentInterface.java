package abstractclasses;

// Payment interface: buy() knows only PaymentMethod;
// the object decides which version of pay() runs.
public class PaymentInterface {

	interface PaymentMethod { void pay(double amount); }

	static class CreditCard implements PaymentMethod {
		public void pay(double amount) {
			System.out.println("Card: " + amount + " TL");
		}
	}

	static class Transfer implements PaymentMethod {
		public void pay(double amount) {
			System.out.println("Transfer: " + (amount + 5) + " TL");
		}
	}

	static void buy(PaymentMethod y, double total) {
		y.pay(total);
	}

	public static void main(String[] args) {
		buy(new CreditCard(), 250.0);   // Card: 250.0 TL
		buy(new Transfer(), 120.0);     // Transfer: 125.0 TL
	}
}

/* Expected output:
Card: 250.0 TL
Transfer: 125.0 TL
*/
