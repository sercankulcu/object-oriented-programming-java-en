package abstractclasses;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

// Lambda expressions: a short way to write a functional interface (one abstract
// method). Ready-made interfaces, filtering, comparison with anonymous classes and uses.
public class LambdaExpressions {

	// Anonymous (Lambda) Functions: the same job written as a named method
	static int add(int x, int y) {
		return x + y;
	}

	@FunctionalInterface
	interface Greeting {
		void greet(String name);
	}

	public static void main(String[] args) throws InterruptedException {
		System.out.println(add(5, 3));   // 8

		// Functional Interface
		Greeting s = name -> System.out.println("Hello " + name);
		s.greet("Ayşe");                     // Hello Ayşe

		// Ready-Made Functional Interfaces
		Consumer<String> print = m -> System.out.println(m);
		print.accept("Consumer ran");        // Consumer ran
		Supplier<Integer> dice = () -> 4;
		System.out.println(dice.get());      // 4
		Function<String, Integer> length = m -> m.length();
		System.out.println(length.apply("Giresun"));   // 7
		Predicate<Integer> isPositive = x -> x > 0;
		System.out.println(isPositive.test(-7));       // false

		// Filtering with Predicate: Code Tracing
		{
			Predicate<Integer> isEven = x -> x % 2 == 0;
			List<Integer> numbers = Arrays.asList(3, 8, 5, 12);
			List<Integer> result = new ArrayList<>();
			for (int n : numbers) {
				if (isEven.test(n)) {
					result.add(n);
				}
			}
			System.out.println(result);       // [8, 12]
		}

		// Lambda Example: Filtering a List
		{
			IntBinaryOperator sum = (int x, int y) -> x + y;
			System.out.println(sum.applyAsInt(5, 3));   // 8

			List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
			List<Integer> evens = numbers.stream().
								filter(n -> n % 2 == 0).
								collect(Collectors.toList());
			System.out.println(evens);                                 // [2, 4, 6]
			System.out.println(numbers.stream().map(n -> n * n).toList()); // [1, 4, 9, 16, 25, 36, 49]
		}

		// Lambda and Anonymous Class
		Runnable r1 = new Runnable() {
			@Override
			public void run() {
				System.out.println("Anonymous class");
			}
		};
		Runnable r2 =
				() -> System.out.println("Lambda");
		r1.run();   // Anonymous class
		r2.run();   // Lambda

		int vat = 20;
		Function<Integer, Integer> taxed =
				price -> price + price * vat / 100;
		System.out.println(taxed.apply(150)); // 180
		// vat = 18;  // if added: compile error
		// compile error: local variables referenced from
		//   a lambda expression must be final
		//   or effectively final

		// Uses
		List<String> names = new ArrayList<>(List.of("Zeynep", "Ali", "Mehmet"));
		names.sort((a, b) -> a.length() - b.length());
		System.out.println(names);   // [Ali, Zeynep, Mehmet]
		names.forEach(name -> System.out.println("Hello " + name));
		// Hello Ali
		// Hello Zeynep
		// Hello Mehmet
		Thread t = new Thread(() -> System.out.println("Thread ran"));
		t.start();
		t.join();                     // Thread ran
	}
}

/* Expected output:
8
Hello Ayşe
Consumer ran
4
7
false
[8, 12]
8
[2, 4, 6]
[1, 4, 9, 16, 25, 36, 49]
Anonymous class
Lambda
180
[Ali, Zeynep, Mehmet]
Hello Ali
Hello Zeynep
Hello Mehmet
Thread ran
*/
