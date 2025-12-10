[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/VTH7QvCq)
# GUI Programming Assignments

## Problem 1: Fahrenheit to Celsius Converter

![Problem 1 Screenshot](images/image_1.png)

### Objective

In this assignment, you will create a simple Java GUI application that converts temperatures between Fahrenheit and Celsius. The program will provide a user-friendly interface where users can input a temperature value in one unit, and upon clicking a button, the application will convert the value to the other unit.

### Requirements

**Text Fields:**
- Create two text fields:
  - One for entering a temperature in Fahrenheit.
  - One for entering a temperature in Celsius.

**Buttons:**
- Add two buttons:
  - A button to convert from Fahrenheit to Celsius.
  - A button to convert from Celsius to Fahrenheit.

**Labels:**
- Add labels to clearly indicate the purpose of each text field and button (e.g., "Enter Fahrenheit:", "Enter Celsius:", "Convert to Celsius", "Convert to Fahrenheit").

**Functionality:**
- When the user enters a value in one text field and clicks the corresponding button, the program should:
  - Validate the input to ensure it is numeric.
  - Perform the appropriate conversion:
    - Celsius = (Fahrenheit − 32) × 5/9
    - Fahrenheit = (Celsius × 9/5) + 32
  - Display the result in the other text field.

---

## Problem 2: Text Editor

![Problem 2 Screenshot](images/image_2.png)

### Objective

In this assignment, you will create a simple Java GUI application that can load in a raw text file (.txt), display it, and then when you're done, save it. It should also have a spinner that allows you to update the font size.

**Hint:** JTextArea has a `setFont()` method that you can pass a Font object to. I've included an example of this in the starter code. The font object has a `deriveFont()` method that accepts a float (not a double) as a parameter, and will make a new Font object with that value, which you can then pass to the JTextArea to change its font size.

### Requirements

**File Operations:**
- Provide functionality to load and save a raw text file:
  - Add a button or menu item to load a .txt file. Use a file chooser dialog (`JFileChooser`) to allow users to select the file.
  - Add a button or menu item to save the currently displayed text back to a file. Use `JFileChooser` to select the save location.

**Text Display and Editing:**
- Use a `JTextArea` to display and edit the contents of the loaded text file.
- Ensure the text area is scrollable by embedding it in a `JScrollPane`.

**Font Size Adjustment:**
- Add a spinner (`JSpinner`) that allows the user to adjust the font size of the text in the `JTextArea`.
- Implement dynamic font resizing using the `Font.deriveFont(float size)` method and the `JTextArea.setFont()` method.
- Restrict the font size to reasonable limits (e.g., 8 to 72 points).

---

## Problem 3: Integer Calculator

![Problem 3 Screenshot](images/image_3.png)

### Objective

Create a GUI-based calculator in Java that can perform basic arithmetic operations. The calculator should handle input through buttons, display results in a text field, and maintain a running calculation based on user input and selected operations.

### Requirements

**Number Buttons:**
- Include buttons for digits 0 through 9.
- When pressed, these buttons should append the corresponding digit to the current value displayed in the `JTextField`.

**Function Buttons:**
- Implement buttons for the following operations:
  - Addition (+)
  - Multiplication (*)
  - Division (/)
- Clicking a function button should:
  - Perform the selected operation using the background value and the value in the `JTextField`.
  - Update the background value with the result of the operation.
  - Reset the `JTextField` to 0.

**Equal Button (=):**
- When pressed, this button should:
  - Display the current background value in the `JTextField`.

**Clear/Clear Entry Button:**
- Add a button to reset the calculator (`clearButton`):
  - Background value resets to 0.
  - `JTextField` displays 0.
- Add a "Clear Entry" Button (`clearEButton`):
  - Background value doesn't change.
  - `JTextField` resets to 0.

**Initial State:**
- The calculator's background value should start at 0 upon launching.
- The `JTextField` should display 0 by default.

**Error Handling:**
- Prevent division by zero by displaying an error message in a `JOptionPane` if the user attempts it.
