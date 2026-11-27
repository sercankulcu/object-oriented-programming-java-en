// GUI: opens a window
// JPanel example: a button is added to a panel with a background color and the panel is put in the window.
// The window is built on the event dispatch thread (EDT) with SwingUtilities.invokeLater.
import java.awt.Color;
import javax.swing.*;

public class PanelDemo {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JPanel panel = new JPanel();
			panel.setBackground(Color.LIGHT_GRAY);
			panel.add(new JButton("Click"));
			JFrame frame = new JFrame("JPanel Example");
			frame.add(panel);
			frame.setSize(300, 150);
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
		});
	}
}
