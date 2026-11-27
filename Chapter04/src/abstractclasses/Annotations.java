package abstractclasses;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

// Annotations: @FunctionalInterface makes the compiler check a rule;
// a custom annotation kept at RUNTIME is read while running by reflection.
public class Annotations {

	// @FunctionalInterface
	// interface Operation {
	//     int apply(int a, int b);
	//     int negate(int a);   // 2nd abstract method
	// }
	// compile error: Unexpected @FunctionalInterface annotation
	//   Operation is not a functional interface
	//     multiple non-overriding abstract methods
	//     found in interface Operation

	// Fixed version: a single abstract method
	@FunctionalInterface
	interface Operation {
		int apply(int a, int b);
	}

	@Retention(RetentionPolicy.RUNTIME)  // read at run time
	@Target(ElementType.METHOD)          // methods only
	@interface Task {
		String author();
		int priority() default 1;
	}

	static class Jobs {
		@Task(author = "Ayşe", priority = 3)
		public void backup() { System.out.println("Backup done"); }
		public void clean() { System.out.println("Cleaned"); }
	}

	public static void main(String[] args) throws Exception {
		Operation multiply = (a, b) -> a * b;
		System.out.println(multiply.apply(6, 7));   // 42

		// in main (reflection, java.lang.reflect.Method):
		Jobs jobs = new Jobs();
		for (Method m : Jobs.class.getDeclaredMethods()) {
			Task g = m.getAnnotation(Task.class);
			if (g != null) {
				System.out.println(m.getName() + ", "
					+ g.author() + ", " + g.priority());
				m.invoke(jobs);
			}
		}
		// backup, Ayşe, 3
		// Backup done
		jobs.clean();   // Cleaned
	}
}

/* Expected output:
42
backup, Ayşe, 3
Backup done
Cleaned
*/
