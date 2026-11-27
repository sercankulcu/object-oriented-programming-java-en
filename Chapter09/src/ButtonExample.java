// GUI: opens a window
// JButton and ActionListener: counter panels; the listener is written as an anonymous class
// and as a lambda, plus a one-expression lambda for an exit button.
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

@SuppressWarnings("serial")  // Swing subclasses: serialization is not used
public class ButtonExample {

	// The JButton class
	static class CounterPanel extends JPanel {
		private int count = 0;
		private JLabel label = new JLabel("Not clicked yet");

		CounterPanel() {
			JButton button = new JButton("Click");
			button.addActionListener(e -> {
				count++;
				label.setText(count + " click(s)");
			});
			add(button);
			add(label);
		}
	}

	// ActionListener: anonymous class
	static class AnonymousPanel extends JPanel {
		private int count = 0;
		private JLabel label = new JLabel("Count: 0");

		AnonymousPanel() {
			JButton button = new JButton("Anonymous");
			button.addActionListener(new ActionListener() {
				@Override
				public void actionPerformed(ActionEvent e) {
					count++;
					label.setText("Count: " + count);
				}
			});
			add(button);
			add(label);
		}
	}

	// ActionListener: lambda
	static class LambdaPanel extends JPanel {
		private int count = 0;
		private JLabel label = new JLabel("Count: 0");

		LambdaPanel() {
			JButton button = new JButton("Lambda");
			button.addActionListener(e -> {
				count++;
				label.setText("Count: " + count);
			});
			// with a single expression no braces are needed:
			JButton exit = new JButton("Exit");
			exit.addActionListener(e -> System.exit(0));
			add(button);
			add(label);
			add(exit);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JPanel body = new JPanel(new GridLayout(3, 1));
			body.add(new CounterPanel());
			body.add(new AnonymousPanel());
			body.add(new LambdaPanel());
			JFrame window = new JFrame("Button Example");
			window.add(body);
			window.setSize(360, 180);
			window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			window.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
