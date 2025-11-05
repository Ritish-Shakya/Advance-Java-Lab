import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorApp extends JFrame implements ActionListener {

    private JTextField display;
    private JPanel buttonPanel;
    private StringBuilder currentInput;
    private char operator;
    private double num1, num2, result;

    public CalculatorApp() {
        // JFrame setup
        setTitle("Swing Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Display field
        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display, BorderLayout.NORTH);

        // Panel with GridLayout for buttons
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 10, 10));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
        currentInput = new StringBuilder();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if (Character.isDigit(command.charAt(0))) {
            // If a digit is pressed
            currentInput.append(command);
            display.setText(currentInput.toString());

        } else if (command.equals("C")) {
            // Clear
            currentInput.setLength(0);
            display.setText("");
            num1 = num2 = result = 0;

        } else if (command.equals("=")) {
            // Evaluate
            try {
                num2 = Double.parseDouble(currentInput.toString());
                switch (operator) {
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        result = (num2 != 0) ? num1 / num2 : 0;
                        break;
                }
                display.setText(String.valueOf(result));
                currentInput.setLength(0);
            } catch (Exception ex) {
                display.setText("Error");
            }

        } else {
            // Operator pressed
            try {
                num1 = Double.parseDouble(currentInput.toString());
                operator = command.charAt(0);
                currentInput.setLength(0);
            } catch (Exception ex) {
                display.setText("Error");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp().setVisible(true));
    }
}
