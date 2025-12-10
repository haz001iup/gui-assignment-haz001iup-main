import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConverterFrame extends JFrame implements ActionListener {

    private JTextField fahrenheitField;
    private JTextField celsiusField;
    private JButton fToCButton;
    private JButton cToFButton;

    public ConverterFrame() {
        setTitle("Fahrenheit / Celsius Converter");
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel fLabel = new JLabel("Enter Fahrenheit:");
        JLabel cLabel = new JLabel("Enter Celsius:");

        fahrenheitField = new JTextField(10);
        celsiusField = new JTextField(10);

        fToCButton = new JButton("Convert to Celsius");
        cToFButton = new JButton("Convert to Fahrenheit");

        fToCButton.addActionListener(this);
        cToFButton.addActionListener(this);

        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(fLabel, gbc);

        gbc.gridx = 1;
        add(fahrenheitField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(cLabel, gbc);

        gbc.gridx = 1;
        add(celsiusField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(fToCButton, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        add(cToFButton, gbc);

        pack();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == fToCButton) {
            try {
                double f = Double.parseDouble(fahrenheitField.getText());
                double c = (f - 32) * 5.0 / 9.0;
                celsiusField.setText(String.format("%.2f", c));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Fahrenheit.");
            }
        } 
        
        else if (e.getSource() == cToFButton) {
            try {
                double c = Double.parseDouble(celsiusField.getText());
                double f = (c * 9.0 / 5.0) + 32;
                fahrenheitField.setText(String.format("%.2f", f));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for Celsius.");
            }
        }
    }

    public static void main(String[] args) {
        ConverterFrame frame = new ConverterFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
