# Banking Application GUI (Java Swing)

## Project Overview
This is a simple desktop Banking Application developed using Java Swing. It demonstrates GUI programming concepts including Swing components, event handling, and layout managers.

## Features
- Displays demo account holder name and account number.
- Displays the current account balance.
- Deposit money into the account.
- Withdraw money with an insufficient-balance check.
- Validates empty, non-numeric, zero, and negative amounts.
- Stores transaction history in a table during the current application session.
- Shows success and error messages using `JOptionPane`.

## Concepts Used
- **AWT:** `Color`, `Font`, `Dimension`, `GridLayout`, `BorderLayout`, `GridBagLayout`.
- **Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JComboBox`, `JButton`, `JTable`, `JScrollPane`, `JOptionPane`.
- **Event Handling:** `ActionListener` through button `addActionListener(...)` callbacks.
- **Layout Managers:** `BorderLayout`, `GridLayout`, `GridBagLayout`, `BoxLayout`.
- **Table Model:** `DefaultTableModel` for transaction history.

## Requirements
- JDK 8 or later
- Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans, or VS Code with Java extensions) or terminal

## Project Structure
```text
BankingApplicationGUI/
├── BankingApplicationGUI.java
└── README.md
```

## How to Run

### Using Terminal / Command Prompt
1. Extract the ZIP file.
2. Open a terminal in the extracted `BankingApplicationGUI` folder.
3. Compile the source file:
   ```bash
   javac BankingApplicationGUI.java
   ```
4. Run the application:
   ```bash
   java BankingApplicationGUI
   ```

### Using an IDE
1. Create or open a Java project.
2. Add `BankingApplicationGUI.java` to the source folder.
3. Run the `main()` method.

## How to Use
1. Launch the application.
2. Select **Deposit** or **Withdraw**.
3. Enter a positive amount.
4. Optionally enter a transaction description.
5. Click **Submit Transaction**.
6. The balance and transaction history will update.

## Important Note
This is an educational demonstration only. It does not connect to a real bank, use a database, authenticate users, or persist transactions after the application closes. Do not enter real banking credentials or financial information.
