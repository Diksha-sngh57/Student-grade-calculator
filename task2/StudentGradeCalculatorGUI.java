import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeCalculatorGUI extends JFrame {
    private JTextField numSubjectsField, marksField[];
    private JTextArea resultArea;
    private JButton calculateButton;

    public StudentGradeCalculatorGUI() {
        // Set up the frame for full screen
        setTitle("Student Grade Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true); // Remove window decorations

        // Get the screen dimensions and set full screen
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Maximize the frame
        gd.setFullScreenWindow(this); // Set to full screen

        // Layout
        setLayout(new BorderLayout());

        // Panel for input
        JPanel inputPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Number of subjects input
        inputPanel.add(new JLabel("Enter number of subjects:"));
        numSubjectsField = new JTextField(5);
        inputPanel.add(numSubjectsField);

        // Dynamic marks input
        JPanel marksPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        marksPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        inputPanel.add(marksPanel);

        // Calculate button
        calculateButton = new JButton("Calculate Grade");
        calculateButton.setEnabled(false);
        calculateButton.addActionListener(e -> calculateGrade());
        inputPanel.add(calculateButton);

        // Result area with minimum size 200x200
        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);
        resultArea.setMinimumSize(new Dimension(200, 200));
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        // Add input panel
        add(inputPanel, BorderLayout.NORTH);

        // Action listener for number of subjects
        numSubjectsField.addActionListener(e -> {
            int num = Integer.parseInt(numSubjectsField.getText());
            marksField = new JTextField[num];
            marksPanel.removeAll();
            for (int i = 0; i < num; i++) {
                marksPanel.add(new JLabel("Subject " + (i + 1) + " marks (0-100):"));
                marksField[i] = new JTextField(5);
                marksPanel.add(marksField[i]);
            }
            marksPanel.revalidate();
            marksPanel.repaint();
            calculateButton.setEnabled(true);
        });

        setVisible(true);
    }

    private void calculateGrade() {
        try {
            int numSubjects = Integer.parseInt(numSubjectsField.getText());
            int[] marks = new int[numSubjects];
            int totalMarks = 0;

            // Validate and collect marks
            for (int i = 0; i < numSubjects; i++) {
                marks[i] = Integer.parseInt(marksField[i].getText());
                if (marks[i] < 0 || marks[i] > 100) {
                    JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100!");
                    return;
                }
                totalMarks += marks[i];
            }

            // Calculate average percentage
            double averagePercentage = (double) totalMarks / numSubjects;

            // Grade calculation
            String grade;
            if (averagePercentage >= 90) grade = "A+";
            else if (averagePercentage >= 80) grade = "A";
            else if (averagePercentage >= 70) grade = "B";
            else if (averagePercentage >= 60) grade = "C";
            else if (averagePercentage >= 50) grade = "D";
            else grade = "F";

            // Display results
            resultArea.setText("--- Results ---\n");
            resultArea.append("Total Marks: " + totalMarks + "\n");
            resultArea.append(String.format("Average Percentage: %.2f%%\n", averagePercentage));
            resultArea.append("Corresponding Grade: " + grade + "\n");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentGradeCalculatorGUI::new);
    }
}