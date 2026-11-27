// Three execute methods: execute (CREATE), executeUpdate (INSERT/UPDATE/DELETE -> row count),
// executeQuery (SELECT -> ResultSet). Programs like the ones in the slides are run in turn on the same
// sample.db; the file is deleted at the end.
public class ThreeExecuteMethods {
	public static void main(String[] args) {
		Connect.deleteFile();        // clean start
		Connect.run();               // Connected!
		CreateTable.run();           // Table created!
		InsertData.run();            // Data inserted! (1 row)
		ReadData.run();              // ID: 1, Name: Ahmet Yılmaz, Email: ahmet@example.com
		UpdateData.run();            // Data updated! (1 row)
		ReadData.run();              // ID: 1, Name: Mehmet Akdeniz, Email: ahmet@example.com
		DeleteData.run();            // Data deleted! (1 row)
		ReadData.run();              // (empty: no rows)
		DeleteData.run();            // Data deleted! (0 row)
		Connect.deleteFile();
	}
}

/* Expected output:
Connected!
Table created!
Data inserted! (1 row)
ID: 1, Name: Ahmet Yılmaz, Email: ahmet@example.com
Data updated! (1 row)
ID: 1, Name: Mehmet Akdeniz, Email: ahmet@example.com
Data deleted! (1 row)
Data deleted! (0 row)
*/
