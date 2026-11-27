package encapsulation;

import encapsulation.AccessMethods.DigitalClock;
import encapsulation.BankAccountExample.BankAccount;
import encapsulation.ImmutableMoney.Money;
import encapsulation.LeakedReference.ReportCard;

// Sample problems: the questions on the slides about the DigitalClock,
// BankAccount, ReportCard and Money classes.
public class SampleProblems {

	static void problem1() {
		DigitalClock t = new DigitalClock();
		t.setHour(25);
		t.setMinute(30);
		t.setSecond(-1);
		t.setSecond(59);
		t.show();                  // 00:30:59

		DigitalClock a = new DigitalClock();
		DigitalClock b = a;
		a.setMinute(15);
		b.setMinute(45);
		b = new DigitalClock();
		b.setMinute(10);
		System.out.println(a.getMinute() + " " + b.getMinute());   // 45 10
	}

	static class Test {
		public static void main(String[] args) {
			DigitalClock s = new DigitalClock();
			s.setSecond(30);                    // A
			// int x = s.second;                // B: second has private access in DigitalClock
			System.out.println(s.getSecond());  // C   -> 30
			// s.getSecond() = 10;              // D: unexpected type, required: variable, found: value
			// s.setSecond("40");               // E: incompatible types: String cannot be converted to int
		}
	}

	static void problem3() {
		BankAccount h = new BankAccount(111, 1000.0, "Checking");
		h.withdraw(5000.0);          // Insufficient balance.
		h.deposit(-50.0);            // Invalid deposit amount.
		h.addInterest(3.0);          // Interest applies only to savings accounts.
		h.withdraw(250.0);           // 250.0 TL withdrawn. New balance: 750.0
		BankAccount v = new BankAccount(222, 100.0, "Savings");
		h.transfer(v, 1000.0);       // Insufficient balance or invalid amount.
		h.transfer(v, 750.0);        // 750.0 TL deposited. New balance: 850.0
									 // 750.0 TL transferred. New balance: 0.0
		System.out.println(h.getBalance() + " " + v.getBalance());   // 0.0 850.0
	}

	static void problem4() {
		int[] d = {50, 60};
		ReportCard k = new ReportCard(d);
		int[] g = k.getGrades();
		g[0] = 100;
		d[1] = 100;
		System.out.println(k.average());   // 100.0

		// the same steps with a ReportCard that makes defensive copies
		int[] d2 = {50, 60};
		DefensiveCopying.ReportCard k2 = new DefensiveCopying.ReportCard(d2);
		int[] g2 = k2.getGrades();
		g2[0] = 100;
		d2[1] = 100;
		System.out.println(k2.average());  // 55.0

		Money p = new Money(100, "TL");
		p.plus(p);
		p = p.plus(p);
		p.plus(new Money(1, "TL"));
		System.out.println(p);              // 2.00 TL
	}

	public static void main(String[] args) {
		problem1();
		Test.main(args);
		problem3();
		problem4();
	}
}

/* Expected output:
00:30:59
45 10
30
Insufficient balance.
Invalid deposit amount.
Interest applies only to savings accounts.
250.0 TL withdrawn. New balance: 750.0
Insufficient balance or invalid amount.
750.0 TL deposited. New balance: 850.0
750.0 TL transferred. New balance: 0.0
0.0 850.0
100.0
55.0
2.00 TL
*/
