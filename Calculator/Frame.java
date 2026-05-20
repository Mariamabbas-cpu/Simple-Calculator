package Calculator;



import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Frame {
	JTextField textfield1;
	JTextField textfield2;
	double num1 = 0;
	double num2 = 0;
	boolean calculated = false;
	String operator = "";
	JMenuBar menubar;
	JMenu thememenu;
	JButton history;
	JPanel panel1;
	JPanel panel2;
	HistoryManager historyManager = new HistoryManager(); // calling history class
	JPanel historyPanel;
	JTextArea historyArea;
	boolean historyVisible = false;
	JLabel historyTitle = new JLabel("History");
	JButton clearHistoryBtn;
	JPanel bottomPanel;
	CalculatorHandler handler;

	public Frame() {
		handler = new CalculatorHandler(this); // ربط الـ Handler بالـ Frame

		JFrame frame = new JFrame("Calculator");
		frame.setSize(650, 650);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new BorderLayout());
		frame.setBackground(Color.BLACK);
		frame.setResizable(false);
		frame.setIconImage(new ImageIcon("Images/calc.png").getImage());
		frame.setLocationRelativeTo(null);
		menubar = new JMenuBar();
		menubar.setOpaque(true);
		menubar.setBackground(Color.BLACK);
		menubar.setLayout(new GridLayout(1, 3, 1, 1));
		menubar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
 
		JMenu iomenu = new JMenu("Mode                          ▶");
		handler.addarrow(iomenu, "Mode");
		CalculatorStyle.stylemenu(iomenu);
		iomenu.setForeground(Color.WHITE);
		JMenuItem on = new JMenuItem("ON");
		JMenuItem off = new JMenuItem("OFF");
		CalculatorStyle.styleitem(on);
		CalculatorStyle.styleitem(off);
		on.addActionListener(handler);
		off.addActionListener(handler);
		iomenu.add(off);
		iomenu.add(on);
		menubar.add(iomenu);
 
		thememenu = new JMenu("Theme                          ▶");
		handler.addarrow(thememenu, "Theme");
		CalculatorStyle.stylemenu(thememenu);
		JMenuItem light = new JMenuItem("☀️ Light");
		JMenuItem dark = new JMenuItem("🌙 Dark");
		CalculatorStyle.styleitem(light);
		CalculatorStyle.styleitem(dark);
		light.addActionListener(handler);
		dark.addActionListener(handler);
		thememenu.add(light);
		thememenu.add(dark);
 
		history = new JButton("History");
		CalculatorStyle.styleButton(history, new Color(50, 50, 50));
		history.addActionListener(handler);
		history.setFont(new Font("Tahoma", Font.BOLD, 18));
		history.setHorizontalAlignment(SwingConstants.CENTER);
		menubar.add(history);
		menubar.add(thememenu);
		frame.setJMenuBar(menubar);
 
		panel1 = new JPanel();
		panel1.setBackground(Color.BLACK);
		panel1.setLayout(new GridLayout(2, 1, 5, 5));
		panel1.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
		panel1.setPreferredSize(new Dimension(500, 130));
		
		textfield1 = new JTextField();
		textfield1.setFont(new Font("Tahoma", Font.PLAIN, 16));
		textfield1.setForeground(Color.LIGHT_GRAY);
		textfield1.setBackground(Color.BLACK);
		textfield1.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
		textfield1.setHorizontalAlignment(JTextField.RIGHT);
		textfield1.setEditable(false);
		panel1.add(textfield1);
		
		textfield2 = new JTextField();
		textfield2.setEditable(false);
		textfield2.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
		textfield2.setForeground(Color.WHITE);
		textfield2.setBackground(Color.BLACK);
		textfield2.setFont(new Font("Tahoma", Font.BOLD, 30));
		textfield2.setHorizontalAlignment(JTextField.RIGHT);
		panel1.add(textfield2);
 
		panel2 = new JPanel();
		panel2.setBackground(Color.BLACK);
		panel2.setLayout(new GridLayout(5, 4, 5, 5));
		panel2.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
		String[] buttonLabels = {
				"AC", "⌫", "%", "÷",
				"7", "8", "9", "×",
				"4", "5", "6", "-",
				"1", "2", "3", "+",
				"00", "0", ".", "="
		};
		for (String label : buttonLabels) {
			 JButton button = new JButton(label);
 
			 if (label.equals("÷") || label.equals("×") || label.equals("-") || label.equals("+") || label.equals("=")) {
				 CalculatorStyle.styleButton(button, new Color(255, 153, 51)); 
			 } else if (label.equals("AC") || label.equals("⌫") || label.equals("%")) {
				 CalculatorStyle.styleButton(button, new Color(110, 110, 110)); 
			 } else {
				 CalculatorStyle.styleButton(button, new Color(50, 50, 50)); 
			 }
			 button.addActionListener(handler);
			 panel2.add(button);
		}
 
		JPanel mainCalcContainer = new JPanel(new BorderLayout());
		mainCalcContainer.setBackground(Color.BLACK);
		mainCalcContainer.add(panel1, BorderLayout.NORTH);
		mainCalcContainer.add(panel2, BorderLayout.CENTER);
		frame.add(mainCalcContainer, BorderLayout.CENTER);
 
		historyPanel = new JPanel(new BorderLayout());
		historyPanel.setBackground(Color.BLACK);
		historyPanel.setPreferredSize(new Dimension(280, 500));
		historyPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
		historyTitle = new JLabel("History");
		historyTitle.setForeground(Color.WHITE);
		historyTitle.setFont(new Font("Tahoma", Font.BOLD, 18));
		historyTitle.setHorizontalAlignment(JLabel.LEFT);
		historyTitle.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 0));
 
		clearHistoryBtn = new JButton("🗑️"); 
		clearHistoryBtn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
		clearHistoryBtn.setForeground(Color.WHITE);
		clearHistoryBtn.setBackground(Color.BLACK);
		clearHistoryBtn.setFocusPainted(false);
		clearHistoryBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
		clearHistoryBtn.addActionListener(handler);
		clearHistoryBtn.setFocusPainted(false);
		clearHistoryBtn.setContentAreaFilled(false);
		clearHistoryBtn.setBorderPainted(false);
 
		bottomPanel = new JPanel();
		bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
		bottomPanel.setBackground(Color.BLACK);
		bottomPanel.add(clearHistoryBtn);
		historyPanel.add(bottomPanel, BorderLayout.SOUTH);
 
		historyArea = new JTextArea("No history yet");
		historyArea.setEditable(false);
		historyArea.setBackground(Color.BLACK);
		historyArea.setForeground(Color.WHITE);
		historyArea.setFont(new Font("Tahoma", Font.PLAIN, 14));
		historyArea.setLineWrap(true);
		historyArea.setWrapStyleWord(true);
		
		JScrollPane scrollPane = new JScrollPane(historyArea);
		scrollPane.setBorder(null);
		historyPanel.add(historyTitle, BorderLayout.NORTH);
		historyPanel.add(scrollPane, BorderLayout.CENTER);
		historyPanel.setVisible(false);
 
		frame.add(historyPanel, BorderLayout.EAST);		
		frame.setVisible(true);
	}
}