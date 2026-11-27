package objectsclasses;

// Member inner class (code tracing): the inner object reads the field of
// the outer object it was created from (o2.count = 8).
public class MemberInnerTrace {

	static class Outer {
		private int count = 5;
		class MemberInner {
			void display() {
				System.out.println("count = " + count);
			}
		}
		public static void main(String[] args) {
			Outer o1 = new Outer();
			Outer o2 = new Outer();
			o2.count = 8;
			Outer.MemberInner m = o2.new MemberInner();
			m.display();                   // count = 8
			System.out.println(o1.count);  // 5
		}
	}

	public static void main(String[] args) {
		Outer.main(args);
	}
}

/* Expected output:
count = 8
5
*/
