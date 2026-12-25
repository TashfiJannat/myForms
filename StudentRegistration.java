import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class StudentRegistration extends JFrame {

    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField3;

    private JRadioButton radioButton1;
    private JRadioButton radioButton2;

    private JCheckBox checkBox1;
    private JCheckBox checkBox2;
    private JCheckBox checkBox3;

    private JComboBox<String> comboBox;

    private JButton submit;

    private JLabel label;

    private static final String[] names = {
        "SWE", "CSE", "EEE"
    };

    public StudentRegistration() {

        super("Student Registration");

        setLayout(new FlowLayout());

        add(new JLabel("First Name:"));
        textField1 = new JTextField(20);
        add(textField1);

        add(new JLabel("Email:"));
        textField2 = new JTextField(20);
        add(textField2);

        add(new JLabel("Address:"));
        textField3 = new JTextField(20);
        add(textField3);

        // Gender radio buttons
        add(new JLabel("Gender:"));

        radioButton1 = new JRadioButton("Male");
        radioButton2 = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();

        genderGroup.add(radioButton1);
        genderGroup.add(radioButton2);

        add(radioButton1);
        add(radioButton2);

        // Department combo box
        add(new JLabel("Department:"));

        comboBox = new JComboBox<String>(names);
        comboBox.setMaximumRowCount(3);

        add(comboBox);

        // Skills checkboxes
        add(new JLabel("Skills:"));

        checkBox1 = new JCheckBox("Java");
        checkBox2 = new JCheckBox("C++");
        checkBox3 = new JCheckBox("Python");

        add(checkBox1);
        add(checkBox2);
        add(checkBox3);

        // Submit button
        submit = new JButton("Submit");
        add(submit);

        label = new JLabel("Enter Student Information");
        add(label);

        // Register event handlers
        TextFieldHandler textHandler = new TextFieldHandler();

        textField1.addActionListener(textHandler);
        textField2.addActionListener(textHandler);
        textField3.addActionListener(textHandler);

        RadioButtonHandler radioHandler = new RadioButtonHandler();

        radioButton1.addItemListener(radioHandler);
        radioButton2.addItemListener(radioHandler);

        CheckBoxHandler checkHandler = new CheckBoxHandler();

        checkBox1.addItemListener(checkHandler);
        checkBox2.addItemListener(checkHandler);
        checkBox3.addItemListener(checkHandler);

        ComboBoxHandler comboHandler = new ComboBoxHandler();

        comboBox.addItemListener(comboHandler);

        SubmitButtonHandler submitHandler =
            new SubmitButtonHandler();

        submit.addActionListener(submitHandler);
    }

    // JTextField event handler
    private class TextFieldHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {

            label.setText("Information entered");
        }
    }

    // JRadioButton event handler
    private class RadioButtonHandler implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent event) {

            if (event.getStateChange() == ItemEvent.SELECTED) {

                if (radioButton1.isSelected()) {
                    label.setText("Male selected");
                }
                else if (radioButton2.isSelected()) {
                    label.setText("Female selected");
                }
            }
        }
    }

    // JCheckBox event handler
    private class CheckBoxHandler implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent event) {

            label.setText("Skills selection updated");
        }
    }

    // JComboBox event handler
    private class ComboBoxHandler implements ItemListener {

        @Override
        public void itemStateChanged(ItemEvent event) {

            if (event.getStateChange() == ItemEvent.SELECTED) {
                label.setText("Department: " +
                    comboBox.getSelectedItem());
            }
        }
    }

    // Submit button event handler
    private class SubmitButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent event) {

            String name = textField1.getText().trim();
            String email = textField2.getText().trim();
            String address = textField3.getText().trim();

            // Validate text fields
            if (name.isEmpty() ||
                email.isEmpty() ||
                address.isEmpty()) {

                JOptionPane.showMessageDialog(
                    StudentRegistration.this,
                    "Please enter all information first!"
                );

                return;
            }

            // Validate gender
            if (!radioButton1.isSelected() &&
                !radioButton2.isSelected()) {

                JOptionPane.showMessageDialog(
                    StudentRegistration.this,
                    "Please select gender!"
                );

                return;
            }

            // Get enum value
            Student.Gender gender;

            if (radioButton1.isSelected()) {
                gender = Student.Gender.MALE;
            }
            else {
                gender = Student.Gender.FEMALE;
            }

            // Get department
            String department =
                (String) comboBox.getSelectedItem();

            // Get selected skills
            String skills = "";

            if (checkBox1.isSelected()) {
                skills += "Java ";
            }

            if (checkBox2.isSelected()) {
                skills += "C++ ";
            }

            if (checkBox3.isSelected()) {
                skills += "Python ";
            }

            if (skills.isEmpty()) {

                JOptionPane.showMessageDialog(
                    StudentRegistration.this,
                    "Please select at least one skill!"
                );

                return;
            }

            // Create Student object
            Student student = new Student(
                name,
                email,
                address,
                gender,
                department,
                skills.trim()
            );

            // Save Student object
            if (ReadFile.saveStudent(student)) {

                JOptionPane.showMessageDialog(
                    StudentRegistration.this,
                    "Student Registered Successfully!\n\n" + student
                );

                textField1.setText("");
                textField2.setText("");
                textField3.setText("");

                genderGroupClear();

                checkBox1.setSelected(false);
                checkBox2.setSelected(false);
                checkBox3.setSelected(false);

                comboBox.setSelectedIndex(0);

                label.setText("Enter Student Information");
            }
        }
    }

    // Clear radio button selection
    private void genderGroupClear() {

        radioButton1.setSelected(false);
        radioButton2.setSelected(false);
    }
}
