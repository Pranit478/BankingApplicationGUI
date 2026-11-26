import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Banking Application GUI
 * Demonstrates Java Swing, event handling, and layout managers.
 */
public class BankingApplicationGUI extends JFrame {
    private final String accountHolder = "Demo User";
    private final String accountNumber = "BA-2026-001";
    private double balance = 5000.00;

    private JLabel balanceLabel;
    private JLabel accountHolderLabel;
    private JLabel accountNumberLabel;
    private JTextField amountField;
    private JTextField descriptionField;
    private JComboBox<String> operationBox;
    private DefaultTableModel tableModel;

    public BankingApplicationGUI() {
        setTitle("Banking Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 600);
        setMinimumSize(new Dimension(750, 520));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(15, 15));
        root.setBorder(new EmptyBorder(18, 18, 18, 18));
        root.setBackground(new Color(242, 246, 250));
        setContentPane(root);

        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createCenterPanel(), BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);

        refreshBalance();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(22, 54, 92));
        header.setBorder(new EmptyBorder(18, 22, 18, 22));

        JLabel title = new JLabel("MY BANK");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Simple • Secure • Convenient");
        subtitle.setForeground(new Color(215, 228, 242));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(title);
        text.add(Box.createVerticalStrut(4));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        return header;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setOpaque(false);
        center.add(createAccountPanel(), BorderLayout.NORTH);

        JPanel lower = new JPanel(new GridLayout(1, 2, 15, 0));
        lower.setOpaque(false);
        lower.add(createTransactionPanel());
        lower.add(createHistoryPanel());
        center.add(lower, BorderLayout.CENTER);
        return center;
    }

    private JPanel createAccountPanel() {
        JPanel panel = cardPanel();
        panel.setLayout(new GridLayout(1, 3, 10, 5));

        accountHolderLabel = infoLabel("ACCOUNT HOLDER", accountHolder);
        accountNumberLabel = infoLabel("ACCOUNT NUMBER", accountNumber);

        JPanel balancePanel = new JPanel();
        balancePanel.setOpaque(false);
        balancePanel.setLayout(new BoxLayout(balancePanel, BoxLayout.Y_AXIS));
        JLabel caption = new JLabel("AVAILABLE BALANCE");
        caption.setForeground(new Color(95, 108, 122));
        caption.setFont(new Font("SansSerif", Font.BOLD, 11));
        balanceLabel = new JLabel();
        balanceLabel.setForeground(new Color(20, 130, 85));
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 25));
        balancePanel.add(caption);
        balancePanel.add(Box.createVerticalStrut(8));
        balancePanel.add(balanceLabel);

        panel.add(accountHolderLabel);
        panel.add(accountNumberLabel);
        panel.add(balancePanel);
        return panel;
    }

    private JLabel infoLabel(String heading, String value) {
        JLabel label = new JLabel("<html><div style='font-size:10px;color:#5f6c7a;font-weight:bold;'>"
                + heading + "</div><div style='font-size:16px;color:#243447;margin-top:8px;'>"
                + value + "</div></html>");
        return label;
    }

    private JPanel createTransactionPanel() {
        JPanel panel = cardPanel();
        panel.setLayout(new BorderLayout(10, 12));

        JLabel heading = sectionTitle("Make a Transaction");
        panel.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 2, 7, 2);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        addFormRow(form, gbc, 0, "Transaction Type");
        operationBox = new JComboBox<>(new String[]{"Deposit", "Withdraw"});
        addFormComponent(form, gbc, 0, operationBox);

        addFormRow(form, gbc, 1, "Amount (₹)");
        amountField = new JTextField();
        amountField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        addFormComponent(form, gbc, 1, amountField);

        addFormRow(form, gbc, 2, "Description");
        descriptionField = new JTextField();
        descriptionField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        addFormComponent(form, gbc, 2, descriptionField);

        JButton submitButton = new JButton("Submit Transaction");
        submitButton.setFocusPainted(false);
        submitButton.setBackground(new Color(31, 111, 178));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        submitButton.setBorder(new EmptyBorder(11, 12, 11, 12));
        submitButton.addActionListener(e -> processTransaction());

        JPanel buttonWrap = new JPanel(new BorderLayout());
        buttonWrap.setOpaque(false);
        buttonWrap.add(submitButton, BorderLayout.CENTER);

        JPanel content = new JPanel(new BorderLayout(8, 12));
        content.setOpaque(false);
        content.add(form, BorderLayout.CENTER);
        content.add(buttonWrap, BorderLayout.SOUTH);
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private void addFormRow(JPanel form, GridBagConstraints gbc, int row, String label) {
        gbc.gridx = 0;
        gbc.gridy = row * 2;
        gbc.gridwidth = 2;
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        fieldLabel.setForeground(new Color(65, 78, 92));
        form.add(fieldLabel, gbc);
    }

    private void addFormComponent(JPanel form, GridBagConstraints gbc, int row, JComponent component) {
        gbc.gridx = 0;
        gbc.gridy = row * 2 + 1;
        gbc.gridwidth = 2;
        component.setFont(new Font("SansSerif", Font.PLAIN, 14));
        component.setPreferredSize(new Dimension(180, 34));
        form.add(component, gbc);
    }

    private JPanel createHistoryPanel() {
        JPanel panel = cardPanel();
        panel.setLayout(new BorderLayout(8, 12));
        panel.add(sectionTitle("Transaction History"), BorderLayout.NORTH);

        String[] columns = {"Date & Time", "Type", "Amount (₹)", "Details"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", Font.PLAIN, 11));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        JLabel note = new JLabel("Demo application — transactions are stored only while the program is running.");
        note.setForeground(new Color(105, 116, 128));
        note.setFont(new Font("SansSerif", Font.ITALIC, 11));

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> dispose());
        footer.add(note, BorderLayout.CENTER);
        footer.add(exitButton, BorderLayout.EAST);
        return footer;
    }

    private JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 231, 238)),
                new EmptyBorder(16, 16, 16, 16)));
        return panel;
    }

    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 17));
        label.setForeground(new Color(35, 52, 71));
        return label;
    }

    private void processTransaction() {
        String rawAmount = amountField.getText().trim();
        String description = descriptionField.getText().trim();
        String type = (String) operationBox.getSelectedItem();

        if (rawAmount.isEmpty()) {
            showError("Please enter an amount.");
            amountField.requestFocus();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(rawAmount);
        } catch (NumberFormatException ex) {
            showError("Enter a valid numeric amount.");
            amountField.requestFocus();
            return;
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            showError("Amount must be greater than zero.");
            amountField.requestFocus();
            return;
        }

        // Round to two decimal places for this demonstration.
        amount = Math.round(amount * 100.0) / 100.0;

        if ("Withdraw".equals(type) && amount > balance) {
            showError("Insufficient balance. Available balance: " + formatMoney(balance));
            return;
        }

        if ("Deposit".equals(type)) {
            balance += amount;
        } else {
            balance -= amount;
        }

        String details = description.isEmpty() ? "-" : description;
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        tableModel.insertRow(0, new Object[]{timestamp, type, String.format("%.2f", amount), details});

        refreshBalance();
        amountField.setText("");
        descriptionField.setText("");
        JOptionPane.showMessageDialog(this,
                type + " successful!\nTransaction amount: " + formatMoney(amount)
                        + "\nUpdated balance: " + formatMoney(balance),
                "Transaction Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshBalance() {
        balanceLabel.setText(formatMoney(balance));
    }

    private String formatMoney(double amount) {
        return String.format("₹ %.2f", amount);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use the default Swing look and feel if system look and feel is unavailable.
            }
            new BankingApplicationGUI().setVisible(true);
        });
    }
}
