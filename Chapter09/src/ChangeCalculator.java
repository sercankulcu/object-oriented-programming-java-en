// GUI: opens a window
// Change calculator: on every keystroke in the amount field a DocumentListener updates the report;
// the amount is divided into coins of 50, 25, 10, 5 and 1 cents.
import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.Document;

@SuppressWarnings({"serial", "this-escape"})  // Swing subclass: serialization is not used
public class ChangeCalculator extends JFrame {
	private JTextField amountField = new JTextField(12);
	private Document doc = amountField.getDocument();
	private JTextArea report = new JTextArea(8, 40);

	public ChangeCalculator() {
		var topPanel = new JPanel();
		topPanel.add(new JLabel("Amount:"));
		topPanel.add(amountField);
		getContentPane().add(topPanel, BorderLayout.NORTH);
		getContentPane().add(new JScrollPane(report),
				BorderLayout.CENTER);
		setBackground(Color.LIGHT_GRAY);
		report.setEditable(false);
		doc.addDocumentListener(new DocumentListener() {
			public void insertUpdate(DocumentEvent e) { updateReport(); }
			public void removeUpdate(DocumentEvent e) { updateReport(); }
			public void changedUpdate(DocumentEvent e) { updateReport(); }
		});
	}

	void updateReport() {
		try {
			var amount = Integer.parseInt(
					doc.getText(0, doc.getLength()));
			int[] coins = {50, 25, 10, 5, 1};
			report.setText(amount
					+ " cents in coins:\n");
			for (int x : coins) {
				report.append(amount / x + " x " + x + "c\n");
				amount %= x;
			}
		} catch (NumberFormatException e) {
			report.setText("Not an integer or out of range");
		} catch (Exception e) {
			report.setText(e.toString());
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			var frame = new ChangeCalculator();
			frame.setTitle("Change Calculator");
			frame.pack();
			frame.setDefaultCloseOperation(
					JFrame.EXIT_ON_CLOSE);
			frame.setVisible(true);
		});
	}
}

/* This program opens a window; its output is on screen and it writes nothing to the console. It cannot run without a display (for example in CI). */
