import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// The Stream API: the filter/map/sorted/collect pipeline, lazy evaluation and
// single use, reduce/groupingBy/joining, primitive streams, side effects in parallel streams.
public class StreamExamples {

	// The Stream API (java.util.stream)
	static void streamApi() {
		List<Integer> grades = Arrays.asList(45, 82, 67, 90, 38, 75);
		List<Integer> passed = grades.stream()
			.filter(n -> n >= 50)
			.map(n -> n + 5)
			.sorted()
			.collect(Collectors.toList());
		System.out.println(passed);   // [72, 80, 87, 95]
	}

	// Lazy Evaluation and Single Use
	static void lazyEvaluation() {
		List<String> names =
			Arrays.asList("Arda", "Ece", "Ayse", "Can");
		Stream<String> pipe = names.stream()
			.filter(s -> s.startsWith("A"))
			.map(String::toUpperCase);
		// No element has been processed yet.
		List<String> result =
			pipe.collect(Collectors.toList());
		System.out.println(result);  // [ARDA, AYSE]
		try {
			pipe.count();   // IllegalStateException
		} catch (IllegalStateException e) {
			System.out.println(e);  // java.lang.IllegalStateException: stream has already been operated upon or closed
		}
	}

	// Stream Pipeline: Code Trace
	static void pipelineTrace() {
		List<String> names = Arrays.asList("Arda", "Ece", "Ayse", "Can");
		Stream<String> pipe = names.stream()
			.filter(s -> { System.out.println("filter " + s);
						   return s.startsWith("A"); })
			.map(s -> { System.out.println("map " + s);
						return s.toUpperCase(); });
		System.out.println("pipe ready");   // pipe ready
		List<String> result = pipe.collect(Collectors.toList());
		// filter Arda, map Arda, filter Ece, filter Ayse, map Ayse, filter Can
		System.out.println(result);         // [ARDA, AYSE]
	}

	// reduce, Collectors and Primitive Streams
	static void reduceCollectors() {
		List<String> fruits = Arrays.asList(
			"pear", "kiwi", "fig", "plum", "lemon");
		int total = Arrays.asList(4, 8, 15, 16, 23)
			.stream().reduce(0, Integer::sum);
		Map<Integer, List<String>> byLen = fruits
			.stream().collect(
				Collectors.groupingBy(String::length));
		String all = fruits.stream()
			.collect(Collectors.joining(", "));
		int t = IntStream.rangeClosed(1, 100).sum();
		Optional<String> z = fruits.stream()
			.filter(m -> m.startsWith("z")).findFirst();
		System.out.println("total = " + total);   // total = 66
		System.out.println("byLen = " + byLen);   // byLen = {3=[fig], 4=[pear, kiwi, plum], 5=[lemon]}
		System.out.println("all = " + all);       // all = pear, kiwi, fig, plum, lemon
		System.out.println("t = " + t);           // t = 5050
		System.out.println(z.orElse("none"));     // none
	}

	// Side Effects and Parallel Streams
	static void sideEffects() {
		List<Integer> list = new ArrayList<>();
		try {
			IntStream.range(0, 10000).parallel()
				.forEach(list::add);          // WRONG: shared list
			System.out.println("WRONG way: " + list.size() + " items");  // usually fewer than 10000
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("WRONG way: " + e.getClass().getSimpleName());  // ArrayIndexOutOfBoundsException
		}

		List<Integer> safe = IntStream.range(0, 10000).parallel()
			.boxed()
			.collect(Collectors.toList()); // RIGHT: 10000 items
		System.out.println("RIGHT way: " + safe.size() + " items");      // RIGHT way: 10000 items
	}

	public static void main(String[] args) {
		streamApi();
		lazyEvaluation();
		pipelineTrace();
		reduceCollectors();
		sideEffects();
	}
}

/* Note: the output of this program varies on every run (timing, random numbers or thread order);
   below is a sample run. */
/* Expected output:
[72, 80, 87, 95]
[ARDA, AYSE]
java.lang.IllegalStateException: stream has already been operated upon or closed
pipe ready
filter Arda
map Arda
filter Ece
filter Ayse
map Ayse
filter Can
[ARDA, AYSE]
total = 66
byLen = {3=[fig], 4=[pear, kiwi, plum], 5=[lemon]}
all = pear, kiwi, fig, plum, lemon
t = 5050
none
WRONG way: 6115 items
RIGHT way: 10000 items
*/
