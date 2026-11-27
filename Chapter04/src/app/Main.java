package app;

import bank.Account;

// Package example: the app package uses bank.Account by importing it.
// > javac -d out src/bank/Account.java src/app/Main.java
// > java -cp out app.Main
public class Main {
	public static void main(String[] args) {
		Account a = new Account();
		a.deposit(250.0);
		System.out.println("Balance: " + a.getBalance());   // Balance: 250.0
	}
}

/* Expected output:
Balance: 250.0
*/
