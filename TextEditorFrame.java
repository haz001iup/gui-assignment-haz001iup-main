// The imports are hints...

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.Font;

public class TextEditorFrame extends JFrame implements ActionListener, ChangeListener{
   private Font currentFont;
   private JScrollPane scrollPane;       // Container adds scroll bar
   private JTextArea outputArea;         // Holds file output
   
   TextEditorFrame() {
      // You can use whatever font you want.
      currentFont = new Font("Times New Roman", 0, 15);

      outputArea = new JTextArea(10, 25);
      scrollPane = new JScrollPane(outputArea);
      outputArea.setEditable(true);
      outputArea.setFont(currentFont);
   }

   @Override
   public void actionPerformed(ActionEvent event) {
     
   }

   @Override
   public void stateChanged(ChangeEvent event) {

   }


    /**
     * I took care of actually saving the file for you.
     * replace the printlns with pop up boxes
     * 
     * @param content the string to save
     * @param filePath the file  where the string will be saved
     */
    public void saveStringToFile(String content, File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write(content);
            System.out.println("File saved successfully at: " + file.getPath());
        } catch (IOException e) {
            System.err.println("An error occurred while saving the file: " + e.getMessage());
        }
    }

   /* Creates a FileReadFrame and makes it visible */
   public static void main(String[] args) {
      // Creates FileReadFrame and its components
      TextEditorFrame myFrame = new TextEditorFrame();

      myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      myFrame.pack();
      myFrame.setVisible(true);
   }
}