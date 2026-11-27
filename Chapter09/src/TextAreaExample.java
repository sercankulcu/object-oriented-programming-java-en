import javax.swing.*;

// JTextArea and JScrollPane: a multi-line text area, setText/append and the line count.
// No window is opened; the text area is created only in memory.
public class TextAreaExample {
	public static void main(String[] args) {
		JTextArea area = new JTextArea(5, 20);
		area.setText("First line\n");
		area.append("Second line\n");
		JScrollPane scroll = new JScrollPane(area);
		System.out.print(area.getText());
		System.out.println(area.getLineCount());
		// First line
		// Second line
		// 3   (the empty line after the final line break is counted too)
		System.out.println(scroll.getViewport().getView() == area);  // true
	}
}

/* Expected output:
First line
Second line
3
true
*/
