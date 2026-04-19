import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {

    JFrame frame;
    JLabel display;

    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    Calculator() {

        // Colors (same style)
        Color lightGray = new Color(212,212,210);
        Color darkGray = new Color(80,80,80);
        Color black = new Color(28,28,28);
        Color orange = new Color(255,149,0);

        // Frame
        frame = new JFrame("Calculator");
        frame.setSize(360,540);
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display
        display = new JLabel("0");
        display.setFont(new Font("Arial", Font.BOLD, 60));
        display.setForeground(Color.WHITE);
        display.setBackground(black);
        display.setOpaque(true);
        display.setHorizontalAlignment(JLabel.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        frame.add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,4));
        panel.setBackground(black);

        // Button names
        String[] buttons = {
            "AC","+/-","%","÷",
            "7","8","9","×",
            "4","5","6","-",
            "1","2","3","+",
            "0",".","=",""
        };

        for(String text : buttons) {

            if(text.equals("")) {
                panel.add(new JLabel()); // empty space
                continue;
            }

            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 25));
            btn.setFocusPainted(false);

            // Colors
            if(text.equals("AC") || text.equals("+/-") || text.equals("%")) {
                btn.setBackground(lightGray);
                btn.setForeground(Color.BLACK);
            }
            else if(text.equals("+") || text.equals("-") || text.equals("×") || text.equals("÷") || text.equals("=")) {
                btn.setBackground(orange);
                btn.setForeground(Color.WHITE);
            }
            else {
                btn.setBackground(darkGray);
                btn.setForeground(Color.WHITE);
            }

            btn.addActionListener(this);
            panel.add(btn);
        }

        frame.add(panel);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String text = ((JButton)e.getSource()).getText();

        // Numbers
        if("0123456789".contains(text)) {
            if(display.getText().equals("0")) {
                display.setText(text);
            } else {
                display.setText(display.getText() + text);
            }
        }

        // Decimal
        else if(text.equals(".")) {
            if(!display.getText().contains(".")) {
                display.setText(display.getText() + ".");
            }
        }

        // Clear
        else if(text.equals("AC")) {
            display.setText("0");
            num1 = num2 = result = 0;
            operator = "";
        }

        // +/- 
        else if(text.equals("+/-")) {
            double num = Double.parseDouble(display.getText());
            num *= -1;
            display.setText(""+num);
        }

        // %
        else if(text.equals("%")) {
            double num = Double.parseDouble(display.getText());
            num /= 100;
            display.setText(""+num);
        }

        // Operators
        else if(text.equals("+") || text.equals("-") || text.equals("×") || text.equals("÷")) {
            num1 = Double.parseDouble(display.getText());
            operator = text;
            display.setText("0");
        }

        // Equals
        else if(text.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            if(operator.equals("+")) result = num1 + num2;
            if(operator.equals("-")) result = num1 - num2;
            if(operator.equals("×")) result = num1 * num2;
            if(operator.equals("÷")) result = num1 / num2;

            display.setText(""+result);
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}