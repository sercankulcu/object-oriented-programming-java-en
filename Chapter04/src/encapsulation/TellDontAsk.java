package encapsulation;

// Tell, don't ask: instead of repeating the rule at every calling place,
// tell the object what to do; the rule stays inside the class.
public class TellDontAsk {

	static class BankAccount {
		private double balance;
		BankAccount(double balance) { this.balance = balance; }
		public double getBalance() { return balance; }
		public void setBalance(double balance) { this.balance = balance; }
		public void withdraw(double amount) {   // the rule is here
			if (amount > 0 && balance >= amount) balance -= amount;
		}
	}

	static class Student {
		private int grade;
		public int getGrade() { return grade; }
		public void setGrade(int grade) { this.grade = grade; }
		public void addPoints(int points) {     // the limit of 100 is here
			grade = Math.min(100, grade + points);
		}
	}

	public static void main(String[] args) {
		BankAccount h = new BankAccount(1000.0);
		Student o = new Student();
		o.setGrade(97);

		// Ask: the same check at every place that withdraws
		if (h.getBalance() >= 300) {
			h.setBalance(h.getBalance() - 300);
		}
		// ...and at every place that adds to the grade
		o.setGrade(Math.min(100, o.getGrade() + 5));
		System.out.println(h.getBalance() + " " + o.getGrade());   // 700.0 100

		// Tell:
		h.withdraw(300);   // the rule is in BankAccount
		o.addPoints(5);    // the limit of 100 is in Student
		System.out.println(h.getBalance() + " " + o.getGrade());   // 400.0 100
	}
}

/* Expected output:
700.0 100
400.0 100
*/
