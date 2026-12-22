import java.awt.*;
import java.awt.event.*;
import java.math.BigDecimal;
import java.math.MathContext;

class SimpleCalculator implements ActionListener {
    static final Color BACKGROUND = new Color(245, 247, 250);
    static final Color TEXT = new Color(31, 41, 55);
    static final Color ERROR = new Color(176, 0, 32);

    Frame f1 = new Frame("Simple Calculator");
    Label l1 = new Label("First Number");
    Label l2 = new Label("Second Number");
    Label l3 = new Label("Result");
    TextField t1 = new TextField(18);
    TextField t2 = new TextField(18);
    TextField t3 = new TextField(18);
    Label message = new Label();
    Button b1 = new Button("Add +");
    Button b2 = new Button("Sub -");
    Button b3 = new Button("Mul *");
    Button b4 = new Button("Div /");
    Button b5 = new Button("Cancel");
    Button b6 = new Button("Clear");

    SimpleCalculator() {
        // Layout managers place the components, so the window can be resized
        Panel fields = new Panel(new GridBagLayout());
        addRow(fields, 0, l1, t1);
        addRow(fields, 1, l2, t2);
        addRow(fields, 2, l3, t3);
        t3.setEditable(false); // the result is only for display

        Panel operations = new Panel(new GridLayout(1, 4, 8, 0));
        operations.add(b1);
        operations.add(b2);
        operations.add(b3);
        operations.add(b4);

        Panel actions = new Panel(new GridLayout(1, 2, 8, 0));
        actions.add(b6);
        actions.add(b5);

        Panel buttons = new Panel(new GridLayout(2, 1, 0, 8));
        buttons.add(operations);
        buttons.add(actions);

        Panel content = new Panel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(16, 20, 0, 20);
        content.add(fields, c);
        c.insets = new Insets(4, 20, 4, 20);
        content.add(message, c);
        c.insets = new Insets(0, 20, 20, 20);
        content.add(buttons, c);

        f1.setBackground(BACKGROUND);
        f1.setForeground(TEXT);
        f1.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        t1.setBackground(Color.WHITE);
        t2.setBackground(Color.WHITE);
        message.setForeground(ERROR);

        // Names for screen readers, which cannot see the labels beside the boxes
        t1.getAccessibleContext().setAccessibleName("First Number");
        t2.getAccessibleContext().setAccessibleName("Second Number");
        t3.getAccessibleContext().setAccessibleName("Result");

        // Registering action listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);

        // Added: lets the window's close button work
        f1.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        f1.add(content);
        f1.pack();
        f1.setMinimumSize(f1.getSize());
        f1.setLocationRelativeTo(null); // centre of the screen
        f1.setVisible(true);
        t1.requestFocus();
    }

    // Adds a label and its text box as one row of the form
    static void addRow(Panel panel, int row, Label label, TextField field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row;
        c.insets = new Insets(4, 0, 4, 12);
        c.anchor = GridBagConstraints.WEST;
        panel.add(label, c);
        c.insets = new Insets(4, 0, 4, 0);
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, c);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Fixed: Cancel is checked before parsing, so it works even with empty boxes
        if (e.getSource() == b5) {
            System.exit(0);
        }
        t3.setText("");
        message.setText("");
        if (e.getSource() == b6) {
            t1.setText("");
            t2.setText("");
            t1.requestFocus();
            return;
        }

        BigDecimal n1 = readNumber(t1, "first number");
        if (n1 == null)
            return;
        BigDecimal n2 = readNumber(t2, "second number");
        if (n2 == null)
            return;

        char operation = '/';
        if (e.getSource() == b1)
            operation = '+';
        else if (e.getSource() == b2)
            operation = '-';
        else if (e.getSource() == b3)
            operation = '*';

        try {
            t3.setText(format(calculate(n1, n2, operation)));
        } catch (ArithmeticException ex) {
            if (operation == '/' && n2.signum() == 0)
                showError("Cannot divide by zero", t2);
            else
                showError("The result is too large", t1);
        }
    }

    // Returns the number in the box, or shows a message and returns null
    BigDecimal readNumber(TextField field, String name) {
        String text = field.getText().trim();
        if (text.isEmpty()) {
            showError("Enter the " + name, field);
            return null;
        }
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException ex) {
            showError("The " + name + " is not a valid number", field);
            return null;
        }
    }

    void showError(String text, TextField field) {
        message.setText(text);
        field.requestFocus();
        field.selectAll();
    }

    // Fixed: BigDecimal keeps decimals (7 / 2 = 3.5) and large results do not overflow
    static BigDecimal calculate(BigDecimal n1, BigDecimal n2, char operation) {
        switch (operation) {
            case '+':
                return n1.add(n2, MathContext.DECIMAL128);
            case '-':
                return n1.subtract(n2, MathContext.DECIMAL128);
            case '*':
                return n1.multiply(n2, MathContext.DECIMAL128);
            default:
                return n1.divide(n2, MathContext.DECIMAL64);
        }
    }

    // Drops extra zeros: 3.50 becomes 3.5, and 1E+2 becomes 100
    static String format(BigDecimal value) {
        BigDecimal result = value.stripTrailingZeros();
        if (result.scale() < 0 && result.scale() > -20)
            result = result.setScale(0);
        return result.toString();
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
