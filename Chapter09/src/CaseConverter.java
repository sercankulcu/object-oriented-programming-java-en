// GUI: opens a window
// Text converter: two buttons convert the text in the text area to lowercase or uppercase.
import java.awt.BorderLayout;
import javax.swing.*;

public class CaseConverter {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var area = new JTextArea("Java Programming", 8, 50);
			var lowerButton = new JButton("To Lowercase");
			var upperButton = new JButton("To Uppercase");
			lowerButton.addActionListener(e ->
					area.setText(area.getText().toLowerCase()));
			upperButton.addActionListener(e ->
					area.setText(area.getText().toUpperCase()));
			var panel = new JPanel();
			panel.add(lowerButton);
			panel.add(upperButton);
			var frame = new JFrame("CaseConverter");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.getContentPane().add(new JScrollPane(area),
					BorderLayout.CENTER);
			frame.getContentPane().add(panel, BorderLayout.SOUTH);
			frame.pack();
			frame.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
