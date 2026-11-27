import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// Turning rows into objects: a Student object is created from each row of the query result;
// the method returns a List<Student>, not rows.
public class RowToObject {

	static class Student {
		private final int id;
		private final String name;
		Student(int id, String name) {
			this.id = id;
			this.name = name;
		}
		public String toString() {
			return "#" + id + " " + name;
		}
	}

	static List<Student> inDept(Connection conn,
			int dept) throws SQLException {
		List<Student> list = new ArrayList<>();
		String sql = "SELECT id, name FROM students "
				+ "WHERE dept_id = ? ORDER BY id";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, dept);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(new Student(rs.getInt("id"),
							rs.getString("name")));
				}
			}
		}
		return list;
	}

	public static void main(String[] args) throws SQLException {
		try (Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:")) {
			SchoolDatabase.create(conn);
			// inside main:
			List<Student> list = inDept(conn, 1);
			for (Student s : list) System.out.println(s);
			// #1 Ada
			// #3 Cem
		}
	}
}

/* Expected output:
#1 Ada
#3 Cem
*/
