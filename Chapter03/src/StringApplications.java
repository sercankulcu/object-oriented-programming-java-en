import java.util.Scanner;

// String applications: palindrome, word frequency, sample problems and exercises.
public class StringApplications {

	// Palindrome: Step by Step
	static void palindrome() {
		String text = "Kayak";
		text = text.toLowerCase();
		String rev = "";
		for (int i = text.length() - 1; i >= 0; i--) {
			rev += text.charAt(i);
		}
		System.out.println(rev);                               // kayak
		System.out.println(text.equals(rev));                  // true
	}

	// Word Frequency
	static void wordFrequency() {
		String text = "One two one six TWO one";
		String[] words = text.toLowerCase().split(" ");
		boolean[] counted = new boolean[words.length];
		for (int i = 0; i < words.length; i++) {
			if (counted[i]) {
				continue; // this word was already counted
			}
			int freq = 1;
			for (int j = i + 1; j < words.length; j++) {
				if (words[i].equals(words[j])) {
					freq++;
					counted[j] = true;
				}
			}
			System.out.println(words[i] + ": " + freq);
		}
		// one: 3
		// two: 2
		// six: 1
	}

	// Word Frequency: Code Tracing
	static void wordFrequencyTrace() {
		String text = "apple Pear apple plum PEAR";
		String[] k = text.toLowerCase().split(" ");
		boolean[] counted = new boolean[k.length];
		for (int i = 0; i < k.length; i++) {
			if (counted[i]) continue;
			int freq = 1;
			for (int j = i + 1; j < k.length; j++) {
				if (k[i].equals(k[j])) {
					freq++;
					counted[j] = true;
				}
			}
			System.out.println(k[i] + ": " + freq);
		}
		// apple: 2
		// pear: 2
		// plum: 1
	}

	// Example Problems (1)
	static void exampleProblems1() {
		String s = "Karadeniz";
		s.toUpperCase();
		String t = s.substring(2, 5);
		System.out.println(t + " " + t.length());              // rad 3
		System.out.println(s.indexOf("de"));                   // 4
		System.out.println(s.indexOf("x"));                    // -1
		System.out.println(1 + 2 + "3" + 4 + 5);               // 3345

		String a = "java";
		String b = "ja" + "va";
		String c = new String("java");
		String d = c;
		System.out.println(a == b);                            // true
		System.out.println(a == c);                            // false
		System.out.println(c == d);                            // true
		System.out.println(a.equals(c));                       // true
	}

	// Example Problems (2)
	public static String initials(String name, String surname) {
		return name.charAt(0) + "." + surname.charAt(0) + ".";
	}

	static void exampleProblems2() {
		String name = "Ali";
		double grade1 = 72.456;
		System.out.printf("[%-5s][%3d][%7.2f]%n", name, 7, grade1);   // [Ali  ][  7][  72.46]

		System.out.println(initials("Sercan", "Külcü"));     // S.K.
		String e = "student@giresun.edu.tr";
		int at = e.indexOf('@');
		System.out.println(e.substring(0, at));                   // student
		System.out.println(e.substring(at + 1));                  // giresun.edu.tr
	}

	// Exercises (1)
	static String reverse(String s) {
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev += s.charAt(i);
		}
		return rev;
	}

	static String capitalize(String word) {
		return word.substring(0, 1).toUpperCase()
				+ word.substring(1).toLowerCase();
	}

	static int count(String s, char target) {
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == target) {
				count++;
			}
		}
		return count;
	}

	// Exercises (2)
	static void exercises2() {
		String word = "Ordu";
		String vowels = "aeıioöuüAEIİOÖUÜ";
		int count = 0;
		for (int i = 0; i < word.length(); i++) {
			char c = word.charAt(i);
			if (vowels.indexOf(c) != -1) {
				count++;
			}
		}
		System.out.println("Vowels: " + count);                   // Vowels: 2

		Scanner k = new Scanner("20\nAli Veli\n");
		System.out.print("Age: ");
		int age = k.nextInt();
		k.nextLine();   // discard the line break
		System.out.print("Name: ");
		String name = k.nextLine();
		System.out.printf("Name: %s, Age: %d%n", name, age);      // Age: Name: Name: Ali Veli, Age: 20
		k.close();
	}

	public static void main(String[] args) {
		palindrome();
		wordFrequency();
		wordFrequencyTrace();
		exampleProblems1();
		exampleProblems2();
		System.out.println(reverse("Giresun"));                   // nuseriG
		System.out.println(capitalize("jAVA"));                   // Java
		System.out.println(count("Karadeniz", 'a'));              // 2
		exercises2();
	}
}

/* Expected output:
kayak
true
one: 3
two: 2
six: 1
apple: 2
pear: 2
plum: 1
rad 3
4
-1
3345
true
false
true
true
[Ali  ][  7][  72.46]
S.K.
student
giresun.edu.tr
nuseriG
Java
2
Vowels: 2
Age: Name: Name: Ali Veli, Age: 20
*/
