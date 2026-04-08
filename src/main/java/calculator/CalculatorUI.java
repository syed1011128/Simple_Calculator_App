package com.calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorUI extends JFrame implements ActionListener {

    private JTextField display;
    private CalculatorLogic logic;

    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewInput = true;

    public CalculatorUI() {
        logic = new CalculatorLogic();
        setTitle("Calculator");
        setSize(320, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        display.setPreferredSize(new Dimension(300, 70));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 8, 8));
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "C",  "+/-", "%",  "/",
            "7",  "8",   "9",  "*",
            "4",  "5",   "6",  "-",
            "1",  "2",   "3",  "+",
            "0",  ".",   "⌫",  "="
        };

        for (String label : buttons) {
            buttonPanel.add(createButton(label));
        }

        JPanel mainPanel = new JPanel(new BorderLayout(0, 10));
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(display, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createButton(String label) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(this);

        if (label.equals("=")) {
            btn.setBackground(new Color(255, 149, 0));
            btn.setForeground(Color.WHITE);
        } else if (label.matches("[/\\*\\-\\+]")) {
            btn.setBackground(new Color(80, 80, 80));
            btn.setForeground(new Color(255, 149, 0));
        } else if (label.equals("C") || label.equals("+/-") || label.equals("%")) {
            btn.setBackground(new Color(160, 160, 160));
            btn.setForeground(Color.BLACK);
        } else {
            btn.setBackground(new Color(50, 50, 50));
            btn.setForeground(Color.WHITE);
        }
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            if (cmd.matches("[0-9]")) {
                if (isNewInput) {
                    display.setText(cmd);
                    isNewInput = false;
                } else {
                    display.setText(display.getText().equals("0") ? cmd : display.getText() + cmd);
                }

            } else if (cmd.equals(".")) {
                if (isNewInput) { display.setText("0."); isNewInput = false; }
                else if (!display.getText().contains("."))
                    display.setText(display.getText() + ".");

            } else if (cmd.equals("⌫")) {
                String current = display.getText();
                display.setText(current.length() > 1 ? current.substring(0, current.length() - 1) : "0");

            } else if (cmd.equals("C")) {
                display.setText("0");
                firstNumber = 0;
                operator = "";
                isNewInput = true;

            } else if (cmd.equals("+/-")) {
                double val = Double.parseDouble(display.getText());
                display.setText(formatResult(-val));

            } else if (cmd.equals("%")) {
                double val = Double.parseDouble(display.getText());
                display.setText(formatResult(val / 100));

            } else if (cmd.matches("[/\\*\\-\\+]")) {
                firstNumber = Double.parseDouble(display.getText());
                operator = cmd;
                isNewInput = true;

            } else if (cmd.equals("=")) {
                if (!operator.isEmpty()) {
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = logic.calculate(firstNumber, secondNumber, operator);
                    display.setText(formatResult(result));
                    operator = "";
                    isNewInput = true;
                }
            }

        } catch (ArithmeticException ex) {
            display.setText("Error: " + ex.getMessage());
            isNewInput = true;
        } catch (NumberFormatException ex) {
            display.setText("Invalid Input");
            isNewInput = true;
        }
    }

    private String formatResult(double result) {
        return (result == (long) result) ? String.valueOf((long) result) : String.valueOf(result);
    }
}
