package Calculator;


import javax.swing.JTextField;

public class CalculatorLogic {

	public static double calculate(double n1, double n2, String op, JTextField textfield2) {
		switch (op) {
			case "+": return n1 + n2;
			case "-": return n1 - n2;
			case "×": return n1 * n2;
			case "÷":
				if (n2 == 0) {
					textfield2.setText("Math Error");
					return Double.NaN;
				}
				return n1 / n2;
			case "%":
				return (n1 % n2);
			default:
				return n1;
		}
	}

	public static String formatNum(double d) {
		if (d == (long) d) {
			return "" + (long) d;  
		} else {
			return "" + d;         
		}
	}
}