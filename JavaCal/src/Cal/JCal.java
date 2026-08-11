package Cal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.Math;

public class JCal extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    JTextField display;
    String current = "";
    double result = 0;
    String operator = "";

    public JCal() {
        setTitle("Scientific Calculator");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 4, 5, 5)); // Increased rows to 9

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "sin", "cos", "tan", "sqrt",
            "log", "C", "←", "%",
            "Even/Odd", "Pos/Neg", "Min", "Max",
            "Abs", "Prime", "Space", ""
        };

        for (String text : buttons) {
            if (text.isEmpty()) {
                panel.add(new JLabel());
            } else {
                JButton btn = new JButton(text);
                btn.setFont(new Font("Arial", Font.BOLD, 16));
                btn.addActionListener(this);
                panel.add(btn);
            }
        }

        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            switch (cmd) {
                case "=":
                    calculate();
                    break;
                case "C":
                    current = "";
                    operator = "";
                    result = 0;
                    display.setText("");
                    break;
                case "←":
                    if (!current.isEmpty()) {
                        current = current.substring(0, current.length() - 1);
                        display.setText(current);
                    }
                    break;
                case "sin":
                case "cos":
                case "tan":
                case "log":
                case "sqrt":
                    calculateScientific(cmd);
                    break;
                case "Even/Odd":
                    checkEvenOdd();
                    break;
                case "Pos/Neg":
                    checkPosNeg();
                    break;
                case "Min":
                    findMin();
                    break;
                case "Max":
                    findMax();
                    break;
                case "Abs":
                    calculateAbs();
                    break;
                case "Prime":
                    checkPrime();
                    break;
                case "Space":
                    current += " ";
                    display.setText(current);
                    break;
                case "+":
                case "-":
                case "*":
                case "/":
                case "%":
                    operator = cmd;
                    result = Double.parseDouble(current);
                    current = "";
                    display.setText("");
                    break;
                default:
                    current += cmd;
                    display.setText(current);
            }
        } catch (Exception ex) {
            display.setText("Error");
            current = "";
            operator = "";
            result = 0;
        }
    }

    private void calculate() {
        double num = Double.parseDouble(current);
        switch (operator) {
            case "+": result += num; break;
            case "-": result -= num; break;
            case "*": result *= num; break;
            case "/": result /= num; break;
            case "%": result %= num; break;
        }
        display.setText(String.valueOf(result));
        current = String.valueOf(result);
    }

    private void calculateScientific(String func) {
        double num = Double.parseDouble(current);
        double res = 0;

        switch (func) {
            case "sin": res = Math.sin(Math.toRadians(num)); break;
            case "cos": res = Math.cos(Math.toRadians(num)); break;
            case "tan": res = Math.tan(Math.toRadians(num)); break;
            case "log": res = Math.log10(num); break;
            case "sqrt": res = Math.sqrt(num); break;
        }

        display.setText(String.valueOf(res));
        current = String.valueOf(res);
    }

    private void checkEvenOdd() {
        if (current.isEmpty()) {
            display.setText("Enter number");
            return;
        }

        int num = (int) Double.parseDouble(current);
        if (num % 2 == 0) {
            display.setText(num + " is Even");
        } else {
            display.setText(num + " is Odd");
        }
    }

    private void checkPosNeg() {
        if (current.isEmpty()) {
            display.setText("Enter number");
            return;
        }

        double num = Double.parseDouble(current);
        if (num > 0) {
            display.setText(num + " is Positive");
        } else if (num < 0) {
            display.setText(num + " is Negative");
        } else {
            display.setText("Zero");
        }
    }

    private void calculateAbs() {
        if (current.isEmpty()) {
            display.setText("Enter number");
            return;
        }

        double num = Double.parseDouble(current);
        display.setText("Abs: " + Math.abs(num));
        current = String.valueOf(Math.abs(num));
    }

    private void checkPrime() {
        if (current.isEmpty()) {
            display.setText("Enter number");
            return;
        }

        int num = (int) Double.parseDouble(current);
        if (num <= 1) {
            display.setText(num + " is Not Prime");
            return;
        }

        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            display.setText(num + " is Prime");
        } else {
            display.setText(num + " is Not Prime");
        }
    }

    private void findMin() {
        try {
            String[] parts = current.trim().split("\\s+");
            if (parts.length == 2) {
                double a = Double.parseDouble(parts[0]);
                double b = Double.parseDouble(parts[1]);
                double min = Math.min(a, b);
                display.setText("Min: " + min);
                current = String.valueOf(min);
            } else {
                display.setText("Enter 2 numbers");
            }
        } catch (Exception e) {
            display.setText("Invalid Input");
        }
    }

    private void findMax() {
        try {
            String[] parts = current.trim().split("\\s+");
            if (parts.length == 2) {
                double a = Double.parseDouble(parts[0]);
                double b = Double.parseDouble(parts[1]);
                double max = Math.max(a, b);
                display.setText("Max: " + max);
                current = String.valueOf(max);
            } else {
                display.setText("Enter 2 numbers");
            }
        } catch (Exception e) {
            display.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new JCal().setVisible(true));
    }
}