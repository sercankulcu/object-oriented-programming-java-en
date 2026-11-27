package bank;

// Package example: the public Account class in the bank package; it is used
// from another package with import bank.Account.
public class Account {
	private double balance;

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
		}
	}

	public double getBalance() {
		return balance;
	}
}
