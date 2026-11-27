package app;

// import bank.Helper;
// compile error: Main2.java:3: error: Helper is not public in bank;
// cannot be accessed from outside package

// Package access: the non-public bank.Helper cannot be imported from
// another package.
public class Main2 {
	public static void main(String[] args) {
		System.out.println("bank.Helper cannot be seen from here");
	}
}

/* Expected output:
bank.Helper cannot be seen from here
*/
