package Calculator;


import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

public class CalculatorHandler implements ActionListener {
	private Frame f;

	public CalculatorHandler(Frame frame) {
		this.f = frame;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String cmd = e.getActionCommand();
 
		// Numbers or decimal point
		if (cmd.matches("[0-9]") || cmd.equals("00") || cmd.equals(".")) {
			if (f.calculated) { 
				f.textfield1.setText("");
				f.textfield2.setText("");
				f.operator = "";
				f.num1 = 0;  
				f.num2 = 0;
				f.calculated = false;
			}
			if (cmd.equals(".") && f.textfield2.getText().contains(".")) {
				return;
			}
			f.textfield2.setText(f.textfield2.getText() + cmd);
		}
		// Operators
		else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("×") || cmd.equals("÷") || cmd.equals("%")) {
			String text = f.textfield2.getText();
			if (text.isEmpty()) {
				return;
			}
			if (f.calculated) {
				f.num1 = Double.parseDouble(f.textfield2.getText());
				f.calculated = false;
			} else {
				f.num1 = Double.parseDouble(text);
			}
			f.operator = cmd;
			f.textfield1.setText(CalculatorLogic.formatNum(f.num1) + " " + f.operator);
			f.textfield2.setText("");
		}
		// Equal
		else if (cmd.equals("=")) {
			if (f.calculated) {
				 return;
			}
			String text = f.textfield2.getText();
			if (text.isEmpty()) {
				return;
			}
			if (f.operator.isEmpty()) {
				f.num2 = Double.parseDouble(text);
				f.textfield1.setText(CalculatorLogic.formatNum(f.num2) + " " + "=");
				f.textfield2.setText(CalculatorLogic.formatNum(f.num2));
				f.historyManager.historyStack.push(CalculatorLogic.formatNum(f.num2) + " " + "= " + CalculatorLogic.formatNum(f.num2));
				f.historyManager.updateHistoryArea(f.historyArea);
				f.calculated = true;
				return;
			}
			f.num2 = Double.parseDouble(text);
			double result = CalculatorLogic.calculate(f.num1, f.num2, f.operator, f.textfield2);
			if (Double.isNaN(result)) return;
 
			f.textfield1.setText(CalculatorLogic.formatNum(f.num1) + " " + f.operator + " " + CalculatorLogic.formatNum(f.num2) + " ="); 
			f.textfield2.setText(CalculatorLogic.formatNum(result)); 
			f.historyManager.historyStack.push(CalculatorLogic.formatNum(f.num1) + " " + f.operator + " " + CalculatorLogic.formatNum(f.num2) + " = " + CalculatorLogic.formatNum(result));
			f.historyManager.updateHistoryArea(f.historyArea);
			f.calculated = true;
		}
		else if (cmd.equals("History")) {
			f.historyVisible = !f.historyVisible;
			f.historyPanel.setVisible(f.historyVisible);
			JFrame frame = (JFrame) f.historyPanel.getTopLevelAncestor();
			if (frame != null) {
				frame.revalidate();
				frame.repaint();
			}
		}
		// Backspace
		else if (cmd.equals("⌫")) {
			if (f.calculated) {
				f.textfield1.setText("");
				f.textfield2.setText("");
				f.calculated = false;
				return; 
			}
			String currentText = f.textfield2.getText();
			if (!currentText.isEmpty()) {
				String newText = currentText.substring(0, currentText.length() - 1);         
				f.textfield2.setText(newText);
			}
		}
		// AC
		else if (cmd.equals("AC")) {
			f.textfield1.setText("");
			f.textfield2.setText("");
			f.num1 = 0;
			f.num2 = 0;
			f.operator = "";
			f.calculated = false;
		}
		else if (cmd.equals("OFF")) {
			f.textfield1.setText("");
			f.textfield2.setText("");
			for (Component c : f.panel1.getComponents()) {
				c.setEnabled(false);
			}
			for (Component c : f.panel2.getComponents()) {
				c.setEnabled(false);
			}
			f.history.setEnabled(false);
			f.thememenu.setEnabled(false);
			f.num1 = f.num2 = 0;
			f.operator = "";
			f.calculated = false;
		}
		else if (cmd.equals("ON")) {
			for (Component c : f.panel1.getComponents()) {
				c.setEnabled(true);
			}
			for (Component c : f.panel2.getComponents()) {
				c.setEnabled(true);
			}
			f.history.setEnabled(true);
			f.thememenu.setEnabled(true);
		}
		else if (cmd.equals("🌙 Dark")) {
			f.panel1.setBackground(Color.BLACK);
			f.panel2.setBackground(Color.BLACK);
			f.textfield1.setBackground(Color.BLACK);
			f.textfield1.setForeground(Color.WHITE);
			f.textfield2.setForeground(Color.WHITE);
			f.textfield2.setBackground(Color.BLACK);
			f.menubar.setBackground(Color.BLACK);
			f.historyPanel.setBackground(Color.BLACK);
			f.historyArea.setBackground(Color.BLACK);
			f.historyArea.setForeground(Color.WHITE);
			f.historyTitle.setForeground(Color.WHITE);
			f.clearHistoryBtn.setForeground(Color.WHITE);
			f.clearHistoryBtn.setBackground(Color.BLACK);
			f.bottomPanel.setBackground(Color.BLACK);
		}
		else if (cmd.equals("☀️ Light")) {
			f.panel1.setBackground(Color.WHITE);
			f.panel2.setBackground(Color.WHITE); 
			f.textfield1.setForeground(Color.BLACK);
			f.textfield2.setForeground(Color.BLACK);
			f.textfield1.setBackground(Color.WHITE);
			f.textfield2.setBackground(Color.WHITE);
			f.menubar.setBackground(Color.WHITE);
			f.clearHistoryBtn.setForeground(Color.BLACK);
			f.clearHistoryBtn.setBackground(Color.WHITE);
			f.historyPanel.setBackground(Color.WHITE);
			f.historyArea.setBackground(Color.WHITE);
			f.historyArea.setForeground(Color.BLACK);
			f.historyTitle.setForeground(Color.BLACK);
			f.bottomPanel.setBackground(Color.WHITE);
		}
		else if (cmd.equals("🗑️")) {
			f.historyManager.historyStack.clear(); 
			f.historyManager.updateHistoryArea(f.historyArea);        
			f.historyArea.setText("No history yet");  
		}
	}

	public void addarrow(JMenu menu, String title) {
		menu.addMenuListener(new MenuListener() {
			@Override
			public void menuSelected(MenuEvent e) {
				menu.setText(title + "                          ▼"); 
			}
			@Override
			public void menuDeselected(MenuEvent e) {
				menu.setText(title + "                          ▶");
			}
			@Override
			public void menuCanceled(MenuEvent e) {
				menu.setText(title + "                          ▶");
			}
		});
	}
}