package Calculator;


import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

public class CalculatorStyle {

	public static void styleButton(JButton button, Color c) {
		button.setFocusPainted(false);
		button.setForeground(Color.WHITE);
		button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
		if (button.getText().equals("⌫")) {
			button.setFont(new Font("Segoe UI Symbol", Font.BOLD, 20));
		} else {
			button.setFont(new Font("Tahoma", Font.BOLD, 20));  
		}
		button.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
		button.setBackground(c);
		button.setContentAreaFilled(false); 
		button.setOpaque(true); 
		button.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent evt) {
				button.setBackground(c.brighter());
			}
			public void mouseExited(MouseEvent evt) {
				button.setBackground(c); 
			}
			public void mousePressed(MouseEvent evt) {
				button.setBackground(c.darker()); 
			}
			public void mouseReleased(MouseEvent evt) {
				button.setBackground(c);
			}
		});
	}

	public static void stylemenu(JMenu m) {
		m.setFont(new Font("Segoe UI Symbol", Font.BOLD, 18));
		m.setBackground(new Color(50, 50, 50));
		m.setOpaque(true);
		m.setForeground(Color.WHITE);
		m.setContentAreaFilled(true);
		m.setBorderPainted(false);
		m.getPopupMenu().setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
	}

	public static void styleitem(JMenuItem im) {
		im.setFont(new Font("SansSerif", Font.PLAIN, 16));
		im.setPreferredSize(new Dimension(211, 30));
		im.setBackground(new Color(50, 50, 50));
		im.setOpaque(true);
		im.setForeground(Color.WHITE);
		im.setBorderPainted(false);
		im.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));			
	}
}