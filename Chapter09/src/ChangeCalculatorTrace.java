import java.awt.*;
import javax.swing.*;

// Traces ChangeCalculator without opening a window: "93" is typed into the amount field,
// the DocumentListener calls updateReport and the report is printed.
public class ChangeCalculatorTrace {
	public static void main(String[] args) throws Exception {
		SwingUtilities.invokeAndWait(() -> {
			var frame = new ChangeCalculator();
			Container content = frame.getContentPane();
			JPanel topPanel = (JPanel) content.getComponent(0);
			JTextField amountField = (JTextField) topPanel.getComponent(1);
			JScrollPane scroll = (JScrollPane) content.getComponent(1);
			JTextArea report = (JTextArea) scroll.getViewport().getView();

			amountField.setText("93");
			System.out.print(report.getText());
			// 93 cents in coins:
			// 1 x 50c
			// 1 x 25c
			// 1 x 10c
			// 1 x 5c
			// 3 x 1c
			amountField.setText("12a");
			System.out.println(report.getText());  // Not an integer or out of range
			frame.dispose();
		});
	}
}
