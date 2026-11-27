// GUI: opens a window
// JLabel and JTextField: a label with a font and color; when Enter is pressed
// the name in the text field is read and written to the greeting label.
import java.awt.*;
import javax.swing.*;

public class LabelAndTextField {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JLabel label = new JLabel("Your name:");
			label.setFont(new Font("SansSerif", Font.BOLD, 14));
			label.setForeground(Color.BLUE);
			JTextField nameField = new JTextField(12);
			JLabel greeting = new JLabel(" ");
			nameField.addActionListener(e -> greeting.setText(
					"Hello, " + nameField.getText() + "!"));

			JPanel panel = new JPanel();
			panel.add(label);
			panel.add(nameField);
			panel.add(greeting);
			JFrame window = new JFrame("JLabel and JTextField");
			window.add(panel);
			window.setSize(420, 100);
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
