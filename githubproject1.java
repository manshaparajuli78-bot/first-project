import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class githubproject1 extends JFrame implements ActionListener{

    private JTextField display;
    private StringBuilder input = new StringBuilder();

    public githubproject1 () {
        setTitle("Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 30));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.BOLD, 24));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String value = e.getActionCommand();

        if (value.equals("C")) {
            input.setLength(0);
            display.setText("");
        } else if (value.equals("=")) {
            try {
                double result = eval(input.toString());
                display.setText(String.valueOf(result));
                input.setLength(0);
            } catch (Exception ex) {
                display.setText("Error");
                input.setLength(0);
            }
        } else {
            input.append(value);
            display.setText(input.toString());
        }
    }

    // Simple expression evaluator
    private double eval(String expression) {
        String operator = "";
        int operatorIndex = -1;

        // find operator
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                operator = String.valueOf(c);
                operatorIndex = i;
                break;
            }
        }

        if (operatorIndex == -1) {
            throw new RuntimeException("Invalid expression");
        }

        double num1 = Double.parseDouble(expression.substring(0, operatorIndex));
        double num2 = Double.parseDouble(expression.substring(operatorIndex + 1));

        switch (operator) {
            case "+": return num1 + num2;
            case "-": return num1 - num2;
            case "*": return num1 * num2;
            case "/": return num1 / num2;
        }

        throw new RuntimeException("Unknown operator");
    }

    public static void main(String[] args) {
        new githubproject1();
    }
}