import java.util.Scanner;

// Tic Tac Toe: char[][] board, taking a move, win and draw checks.
// The moves of the sample game on the slides (1 1, 1 2, 2 2, 2 2, 1 3, 3 3) are read from a fixed string;
// O's second move 2 2 is a filled cell, so the move is asked again.
public class TicTacToe {
	static Scanner scanner = new Scanner("1 1   1 2   2 2   2 2   1 3   3 3");

	public static void main(String[] args) {
		char[][] board = new char[3][3]; // 3x3 board
		char player = 'X'; // the first player is X
		boolean running = true;
		initBoard(board); // all cells empty
		while (running) {
			printBoard(board);
			makeMove(board, player);
			running = isRunning(board, player);
			// switch players
			player = (player == 'X') ? 'O' : 'X';
		}
		printBoard(board);
		// Congratulations, player X wins!
		// -------------
		// | X | O | O |
		// -------------
		// |   | X |   |
		// -------------
		// |   |   | X |
		// -------------
		// The methods must be static; otherwise:
		// compile error: non-static method initBoard(char[][]) cannot be referenced from a static context

		drawCheckTrace();
	}

	public static void initBoard(char[][] board) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				board[i][j] = ' ';
			}
		}
	}

	public static void printBoard(char[][] board) {
		System.out.println("-------------");
		for (int i = 0; i < 3; i++) {
			System.out.print("| ");
			for (int j = 0; j < 3; j++) {
				System.out.print(board[i][j] + " | ");
			}
			System.out.println("\n-------------");
		}
	}

	public static void makeMove(char[][] board, char player) {
		int row, col;
		do {
			System.out.print("Player " + player
					+ "'s turn. Enter row and column (1-3): ");
			row = scanner.nextInt() - 1;
			col = scanner.nextInt() - 1;
		} while (row < 0 || row > 2 || col < 0 || col > 2
				|| board[row][col] != ' ');
		board[row][col] = player;
	}

	public static boolean isRunning(char[][] board, char player) {
		// Check the winning cases
		if ((board[0][0] == player && board[0][1] == player && board[0][2] == player) ||
			(board[1][0] == player && board[1][1] == player && board[1][2] == player) ||
			(board[2][0] == player && board[2][1] == player && board[2][2] == player) ||
			(board[0][0] == player && board[1][0] == player && board[2][0] == player) ||
			(board[0][1] == player && board[1][1] == player && board[2][1] == player) ||
			(board[0][2] == player && board[1][2] == player && board[2][2] == player) ||
			(board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
			(board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
			System.out.println("Congratulations, player " + player + " wins!");
			return false;
		}
		// Check for a draw
		boolean draw = true;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == ' ') {
					draw = false;
					break;
				}
			}
			if (!draw) {
				break;
			}
		}
		if (draw) {
			System.out.println("The game is a draw.");
			return false;
		}
		return true;
	}

	// Draw Check: Code Tracing (a board with an empty cell)
	static void drawCheckTrace() {
		char[][] board = {
			{'X', 'O', 'X'},
			{'O', ' ', 'X'},
			{'O', 'X', 'O'}
		};
		boolean draw = true;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (board[i][j] == ' ') {
					draw = false;
					break;
				}
			}
			if (!draw) {
				break;
			}
		}
		System.out.println(draw ? "draw" : "continue");        // continue
	}
}

/* Expected output:
-------------
|   |   |   | 
-------------
|   |   |   | 
-------------
|   |   |   | 
-------------
Player X's turn. Enter row and column (1-3): -------------
| X |   |   | 
-------------
|   |   |   | 
-------------
|   |   |   | 
-------------
Player O's turn. Enter row and column (1-3): -------------
| X | O |   | 
-------------
|   |   |   | 
-------------
|   |   |   | 
-------------
Player X's turn. Enter row and column (1-3): -------------
| X | O |   | 
-------------
|   | X |   | 
-------------
|   |   |   | 
-------------
Player O's turn. Enter row and column (1-3): Player O's turn. Enter row and column (1-3): -------------
| X | O | O | 
-------------
|   | X |   | 
-------------
|   |   |   | 
-------------
Player X's turn. Enter row and column (1-3): Congratulations, player X wins!
-------------
| X | O | O | 
-------------
|   | X |   | 
-------------
|   |   | X | 
-------------
continue
*/
