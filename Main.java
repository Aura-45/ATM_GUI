
package atm;

import javax.swing.*;
import java.awt.*;

public class ATM extends JFrame {

    private int pin;
    private double balance = 10000;

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JPasswordField createPinField;
    private JPasswordField confirmPinField;
    private JPasswordField loginPinField;

    public ATM() {

        setTitle("ATM Management System");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createPinScreen();
        loginScreen();
        dashboardScreen();

        add(mainPanel);

        cardLayout.show(mainPanel, "CREATE");

        setVisible(true);
    }

    // 1. Create PIN Screen
    private void createPinScreen() {

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 70, 50, 70));

        JLabel title = new JLabel("CREATE ATM PIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        createPinField = new JPasswordField();
        confirmPinField = new JPasswordField();

        JButton createButton = new JButton("Create PIN");

        panel.add(title);
        panel.add(new JLabel("Enter 4 Digit PIN:"));
        panel.add(createPinField);
        panel.add(new JLabel("Confirm PIN:"));
        panel.add(confirmPinField);
        panel.add(createButton);

        createButton.addActionListener(e -> {

            String p1 = new String(createPinField.getPassword());
            String p2 = new String(confirmPinField.getPassword());

            if (!p1.matches("\\d{4}")) {
                JOptionPane.showMessageDialog(this,
                        "PIN must contain exactly 4 digits!");
            }
            else if (!p1.equals(p2)) {
                JOptionPane.showMessageDialog(this,
                        "PIN does not match!");
            }
            else {
                pin = Integer.parseInt(p1);

                JOptionPane.showMessageDialog(this,
                        "PIN Created Successfully!");

                createPinField.setText("");
                confirmPinField.setText("");

                cardLayout.show(mainPanel, "LOGIN");
            }
        });

        mainPanel.add(panel, "CREATE");
    }

    // 2. Login Screen
    private void loginScreen() {

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(70, 80, 70, 80));

        JLabel title = new JLabel("ATM LOGIN", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        loginPinField = new JPasswordField();

        JButton loginButton = new JButton("LOGIN");

        panel.add(title);
        panel.add(new JLabel("Enter ATM PIN:"));
        panel.add(loginPinField);
        panel.add(loginButton);

        loginButton.addActionListener(e -> {

            String entered = new String(loginPinField.getPassword());

            if (entered.equals(String.valueOf(pin))) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                loginPinField.setText("");

                cardLayout.show(mainPanel, "DASHBOARD");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Incorrect PIN!");

                loginPinField.setText("");
            }
        });

        mainPanel.add(panel, "LOGIN");
    }

    // 3. Dashboard Screen
    private void dashboardScreen() {

        JPanel panel = new JPanel(new GridLayout(7, 1, 15, 15));

        panel.setBorder(BorderFactory.createEmptyBorder(
                40, 80, 40, 80));

        JLabel title = new JLabel(
                "WELCOME TO ATM", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 27));

        JButton balanceButton = new JButton("Check Balance");
        JButton withdrawButton = new JButton("Withdraw Money");
        JButton depositButton = new JButton("Deposit Money");
        JButton changePinButton = new JButton("Change PIN");
        JButton exitButton = new JButton("Exit");

        panel.add(title);
        panel.add(balanceButton);
        panel.add(withdrawButton);
        panel.add(depositButton);
        panel.add(changePinButton);
        panel.add(exitButton);

        balanceButton.addActionListener(e -> checkBalance());

        withdrawButton.addActionListener(e -> withdrawMoney());

        depositButton.addActionListener(e -> depositMoney());

        changePinButton.addActionListener(e -> changePin());

        exitButton.addActionListener(e -> System.exit(0));

        mainPanel.add(panel, "DASHBOARD");
    }

    // 4. Check Balance
    private void checkBalance() {

        JOptionPane.showMessageDialog(this,
                "Available Balance: Rs. " + balance);
    }

    // 5. Withdraw Money
    private void withdrawMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter withdrawal amount:");

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid amount!");
            }
            else if (amount > balance) {
                JOptionPane.showMessageDialog(this,
                        "Insufficient Balance!");
            }
            else {
                balance -= amount;

                JOptionPane.showMessageDialog(this,
                        "Withdrawal Successful!\nRemaining Balance: Rs. "
                                + balance);
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number!");
        }
    }

    // 6. Deposit Money
    private void depositMoney() {

        String input = JOptionPane.showInputDialog(
                this, "Enter deposit amount:");

        if (input == null) return;

        try {
            double amount = Double.parseDouble(input);

            if (amount <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Amount!");
            }
            else {
                balance += amount;

                JOptionPane.showMessageDialog(this,
                        "Deposit Successful!\nNew Balance: Rs. "
                                + balance);
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid number!");
        }
    }

    // 7. Change PIN
    private void changePin() {

        JPasswordField oldPinField = new JPasswordField();

        int result = JOptionPane.showConfirmDialog(
                this,
                oldPinField,
                "Enter Current PIN",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String oldPin = new String(oldPinField.getPassword());

        if (!oldPin.equals(String.valueOf(pin))) {

            JOptionPane.showMessageDialog(this,
                    "Incorrect Current PIN!");
            return;
        }

        JPasswordField newPinField = new JPasswordField();

        result = JOptionPane.showConfirmDialog(
                this,
                newPinField,
                "Enter New 4 Digit PIN",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) return;

        String newPin = new String(newPinField.getPassword());

        if (!newPin.matches("\\d{4}")) {

            JOptionPane.showMessageDialog(this,
                    "PIN must contain exactly 4 digits!");

        } else {

            pin = Integer.parseInt(newPin);

            JOptionPane.showMessageDialog(this,
                    "PIN Changed Successfully!");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ATM());
    }
}
