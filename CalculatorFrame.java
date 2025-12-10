import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class CalculatorFrame extends JFrame implements ActionListener{
    private JButton[] numberButtons;
    private JButton plusButton;
    private JButton multiButton;
    private JButton divButton;
    private JButton equalsButton;
    private JButton clearButton;
    private JButton clearEButton;
    private JTextField screenField;

    private int currentValue;  // background value

    CalculatorFrame(){
        setTitle("Calculator");
        GridBagConstraints layoutConst = null;
        setLayout(new GridBagLayout());
        numberButtons = new JButton[10];
        screenField = new JTextField(10);
        screenField.setEditable(false);
        screenField.setHorizontalAlignment(JTextField.RIGHT);
        screenField.setText("0");

        currentValue = 0;

        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(10, 0, 10, 0);
        layoutConst.gridwidth = 3;
        layoutConst.gridx = 0;
        layoutConst.gridy = 0;
        add(screenField,layoutConst);

        for(int x = 0; x < 10; x++){
            numberButtons[x] = new JButton(Integer.toString(x));
            numberButtons[x].addActionListener(this);
            if (x != 0){
                layoutConst = new GridBagConstraints();
                int row = 3 - (x - 1) / 3; // 7–9 row 1, 4–6 row 2, 1–3 row 3
                int col = (x - 1) % 3;     // 0,1,2
                layoutConst.gridx = col;
                layoutConst.gridy = row;
                this.add(numberButtons[x], layoutConst);
            } else{
                layoutConst = new GridBagConstraints();
                layoutConst.insets = new Insets(0, 0, 0, 0);
                layoutConst.gridx = 1;
                layoutConst.gridy = 4;
                this.add(numberButtons[x], layoutConst);
            }
        }

        plusButton = new JButton("+");
        plusButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.gridx = 3;
        layoutConst.gridy = 1;
        this.add(plusButton, layoutConst);

        multiButton = new JButton("*");
        multiButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 2;
        this.add(multiButton, layoutConst);

        divButton = new JButton("/");
        divButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 3;
        this.add(divButton, layoutConst);

        equalsButton= new JButton("=");
        equalsButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.anchor = GridBagConstraints.LINE_START;
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 3;
        layoutConst.gridy = 4;
        this.add(equalsButton, layoutConst);

        clearButton= new JButton("c");
        clearButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 0;
        layoutConst.gridy = 4;
        this.add(clearButton, layoutConst);

        clearEButton= new JButton("e");
        clearEButton.addActionListener(this);
        layoutConst = new GridBagConstraints();
        layoutConst.insets = new Insets(0, 0, 0, 0);
        layoutConst.gridx = 2;
        layoutConst.gridy = 4;
        this.add(clearEButton, layoutConst);
    }

    private int getScreenValue() {
        String text = screenField.getText();
        if (text.equals("") || text.equals("0")) {
            return 0;
        }
        return Integer.parseInt(text);
    }

    private void applyOperation(char op) {
        int entry = getScreenValue();

        if (op == '/' && entry == 0) {
            JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
            screenField.setText("0");
            return;
        }

        if (op == '+') {
            currentValue = currentValue + entry;
        } else if (op == '*') {
            currentValue = currentValue * entry;
        } else if (op == '/') {
            currentValue = currentValue / entry;
        }

        screenField.setText("0");
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        JButton sourceEvent = (JButton) event.getSource();

        if (sourceEvent == clearButton) {
            currentValue = 0;
            screenField.setText("0");
            return;
        }

        if (sourceEvent == clearEButton) {
            screenField.setText("0");
            return;
        }

        if (sourceEvent == plusButton) {
            applyOperation('+');
            return;
        }

        if (sourceEvent == multiButton) {
            applyOperation('*');
            return;
        }

        if (sourceEvent == divButton) {
            applyOperation('/');
            return;
        }

        if (sourceEvent == equalsButton) {
            screenField.setText(Integer.toString(currentValue));
            return;
        }

        // Number buttons
        String digit = sourceEvent.getText();
        String currentText = screenField.getText();
        if (currentText.equals("0")) {
            screenField.setText(digit);
        } else {
            screenField.setText(currentText + digit);
        }
    }

    public static void main(String[] args){
        CalculatorFrame myFrame = new CalculatorFrame();
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.pack();
        myFrame.setVisible(true);
    }
}
