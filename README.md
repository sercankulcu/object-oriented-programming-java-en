# Object-Oriented Programming in Java

Java code examples for the undergraduate **Object-Oriented Programming with Java** course at Giresun University (English edition; the Turkish edition is [object-oriented-programming-java](https://github.com/sercankulcu/object-oriented-programming-java)). Each `ChapterNN/src` folder holds chapter NN of the course and contains the code shown on that chapter's slides as small runnable programs. Class, method and variable names follow the slides, so each program's output can be compared directly with the slide examples.

Course page and slides: <https://sercankulcu.github.io/teaching/object-oriented-programming-with-java/?lang=en>

## Chapters

| Folder | Chapter | Programs |
|---|---|---|
| `Chapter01` | Computers, Computation and Algorithms | First program, number systems, characters, a toy computer and instruction encoding, Babylonian square root, Euclid, flowchart and pseudocode examples (sequence, selection, loops, sentinel value, nested loops, subprograms, desk checking) |
| `Chapter02` | Programming and Java Syntax | Programming paradigms, syntax and semantics, compile errors, bytecode, variables, limits and overflow, literals and constants, type conversion, `char` and `int`, increment/decrement, operators |
| `Chapter03` | Control Structures, Methods, Arrays, Strings, Recursion | `if`/`switch`, loops, `do-while` input, methods, overloading, scope and shadowing, arrays and array algorithms, mean/median/mode, multidimensional arrays, transpose, tic-tac-toe, string basics, comparison and formatting, recursion and Towers of Hanoi |
| `Chapter04` | Objects and Classes, Encapsulation, Inheritance, Polymorphism, Abstract Classes | One package per slide deck: `objectsclasses`, `encapsulation`, `inheritance`, `polymorphism`, `abstractclasses`; the package examples from the slides (`bank`, `animals`, `indoor`, `tr.edu.giresun.bank`, `app`) |
| `Chapter05` | Collections | `Collection` methods, lists, queues, sets, maps, iterators, sorting, `Collections` algorithms, streams, immutable collections, common mistakes |
| `Chapter06` | Exceptions | Exception hierarchy, `try`/`catch`/`finally`, `throw`/`throws`, checked and unchecked exceptions, try-with-resources, custom exceptions, stack traces, propagation |
| `Chapter07` | Testing and Debugging | Manual tests, JUnit 5 tests (assertions, exceptions, parameterized tests, lifecycle, property tests) and the `RunTests` runner, debugging, `jdb`, profiling, lint warnings |
| `Chapter08` | Input and Output | Byte and character streams, buffering, `Scanner` and `PrintWriter`, encodings, random access, serialization, NIO files, channels and buffers, selectors |
| `Chapter09` | Graphics and User Interfaces | Drawing with `Graphics`, `Point` and `Color`, frames and panels, layout managers, buttons, labels and text fields, mouse events, `invokeLater` |
| `Chapter10` | Threads | Creating threads, thread states, `join`, interruption, daemon threads, race conditions, `synchronized`, `volatile`, atomics, locks, deadlock, producer-consumer, `CountDownLatch`, `CyclicBarrier`, `Semaphore`, `Exchanger`, thread pools, `CompletableFuture`, `ThreadLocal` |
| `Chapter11` | Database Programming | JDBC steps with SQLite: creating tables, insert/select/update/delete, `PreparedStatement` and SQL injection, joins and grouping, transactions, batch updates, generated keys, mapping rows to objects |

## Running the examples

Requires **JDK 21**.

Every program has a `main` method and no program waits for keyboard input: programs that demonstrate `Scanner` read from a fixed string, and random numbers use a fixed seed. Code that does not compile on the slides is kept as comments next to a corrected version; runtime errors are caught and their messages printed. Programs that write files delete them before they finish. To compile and run one chapter:

```bash
cd Chapter05/src
javac -d ../bin *.java
java -cp ../bin MapExamples
```

- **`Chapter04`** uses packages, so compile every file under `src` and run classes by their full name:

  ```bash
  javac -d ../bin $(find . -name '*.java')
  java -cp ../bin inheritance.ToStringMethod
  ```

- **`Chapter07`** needs the JUnit 5 jars in `Chapter07/lib`. `RunTests` runs every test class and prints a summary. Some tests on the slides fail on purpose; the summary lists them.

  ```bash
  javac -cp "../lib/*" -d ../bin *.java
  java -cp "../bin;../lib/*" RunTests
  ```

  On macOS and Linux, use `:` instead of `;` in the classpath.

- **`Chapter09`** programs that start with the comment `// GUI` open a window. The other programs in the folder print their results to the console.

- **`Chapter11`** uses the SQLite JDBC driver in `Chapter11/lib`, for example:

  ```bash
  java -cp "../bin;../lib/*" SelectQuery
  ```

  The MySQL example only shows the connection code and reports that no server is available.

Each folder is also an Eclipse project (`File > Import > Existing Projects into Workspace`). The library jars are already on the project classpath.

Comments, identifiers and output are in English. Source files are UTF-8; the few that print Turkish letters (encoding and locale demos) need `javac -encoding UTF-8` on systems whose default encoding is not UTF-8.

## Automatic check

`ci/run_examples.py` compiles every `ChapterNN` folder with JDK 21, runs every program and compares its output with the expected output at the end of the file. GitHub Actions runs it on every push. A program whose output changes from run to run (timings, random numbers, thread order, the network) says so above its expected output and only has to run; the window programs of a Swing chapter are skipped, since the check runs without a screen. To run the check locally:

```bash
python ci/run_examples.py            # every chapter
python ci/run_examples.py Chapter03    # one chapter
```

## Contact

For questions or suggestions, contact [Sercan Külcü](https://github.com/sercankulcu) or open an issue on GitHub.
