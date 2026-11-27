// tr/edu/giresun/bank/report/Report.java
package tr.edu.giresun.bank.report;

// import tr.edu.giresun.bank.Helper;
// error: Helper is not public in tr.edu.giresun.bank; cannot be
// accessed from outside package
// A subpackage is a separate package: it cannot see the package-private members of the parent package.

public class Report {
	// double compute() { return Helper.vat(100); }   // compile error (above)
	double compute() { return 100 * 0.20; }           // fix: without using Helper

	public static void main(String[] args) {
		System.out.println(new Report().compute());   // 20.0
	}
}

/* Expected output:
20.0
*/
