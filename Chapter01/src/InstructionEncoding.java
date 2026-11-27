// Encoding of instructions: splits an 8-bit instruction into an opcode, a
// destination and two source fields (2 bits each).
public class InstructionEncoding {
	public static void main(String[] args) {
		int instr = 0b00110010;
		int opcode = instr / 64;     // first 2 bits
		int dest = (instr / 16) % 4; // next 2 bits
		int src1 = (instr / 4) % 4;  // next 2 bits
		int src2 = instr % 4;        // last 2 bits
		System.out.println(instr);  // 50
		System.out.println(opcode + " " + dest
				+ " " + src1 + " " + src2);  // 0 3 0 2
	}
}

/* Expected output:
50
0 3 0 2
*/
