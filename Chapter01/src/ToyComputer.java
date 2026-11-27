// Toy computer: trace. Runs the machine-language program from the slides (LOAD, ADD,
// STORE, HALT) step by step with a memory array and the register R1.
public class ToyComputer {

	public static void main(String[] args) {
		String[] memory = new String[256];
		// 200: LOAD  R1, [205] ; R1 <- memory[205]
		// 201: ADD   R1, [206] ; R1 <- R1 + memory[206]
		// 202: STORE R1, [207] ; memory[207] <- R1
		// 203: HALT            ; stop
		memory[200] = "LOAD 205";
		memory[201] = "ADD 206";
		memory[202] = "STORE 207";
		memory[203] = "HALT";
		memory[205] = "102";  // data
		memory[206] = "25";   // data
		memory[207] = "0";    // the result goes here

		int pc = 200;  // program counter
		int r1 = 0;    // register R1
		boolean running = true;
		while (running) {
			String[] instr = memory[pc].split(" ");
			pc++;
			switch (instr[0]) {
				case "LOAD" -> r1 = Integer.parseInt(memory[Integer.parseInt(instr[1])]);
				case "ADD" -> r1 = r1 + Integer.parseInt(memory[Integer.parseInt(instr[1])]);
				case "STORE" -> memory[Integer.parseInt(instr[1])] = String.valueOf(r1);
				default -> running = false;  // HALT
			}
			System.out.println(instr[0] + " -> R1 = " + r1 + ", memory[207] = " + memory[207]);
		}
		// LOAD -> R1 = 102, memory[207] = 0
		// ADD -> R1 = 127, memory[207] = 0
		// STORE -> R1 = 127, memory[207] = 127
		// HALT -> R1 = 127, memory[207] = 127
		System.out.println("memory[207] = " + memory[207]);  // memory[207] = 127
	}
}

/* Expected output:
LOAD -> R1 = 102, memory[207] = 0
ADD -> R1 = 127, memory[207] = 0
STORE -> R1 = 127, memory[207] = 127
HALT -> R1 = 127, memory[207] = 127
memory[207] = 127
*/
