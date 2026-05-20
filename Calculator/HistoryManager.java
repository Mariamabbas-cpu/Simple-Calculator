package Calculator;


import java.util.Stack;
import javax.swing.JTextArea;

public class HistoryManager {
	public Stack<String> historyStack = new Stack<>();

	public void updateHistoryArea(JTextArea historyArea) {
		historyArea.setText("");
		if (historyStack.isEmpty()) {
			historyArea.setText("No history yet");
			return;
		}
		for (int i = historyStack.size() - 1; i >= 0; i--) {
			historyArea.append(historyStack.get(i) + "\n");
		}
	}
}