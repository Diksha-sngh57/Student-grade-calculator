# Student Grade Calculator

A simple Java application built with Swing to calculate the total marks, average percentage, and grade based on marks obtained in multiple subjects.

## Description

The Student Grade Calculator allows users to input the number of subjects and the marks obtained (out of 100) for each subject. It then computes the total marks, average percentage, and assigns a grade (A, B, C, D, or F) based on the average. The application features a responsive GUI that adjusts to different window sizes.

## Features
- Input the number of subjects (up to 10).
- Enter marks for each subject (0-100).
- Automatically updates the input fields based on the number of subjects.
- Calculates total marks, average percentage, and assigns a grade.
- Displays results in a user-friendly interface.
- Error handling for invalid inputs.

## Prerequisites
- **Java Development Kit (JDK)**: Version 8 or higher.
- **Integrated Development Environment (IDE)**: Recommended (e.g., VS Code with Java extension, IntelliJ IDEA, or Eclipse).
- No additional dependencies required.

## Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/student-grade-calculator.git
   ```
   (Replace `your-username` and `student-grade-calculator` with your GitHub username and repository name.)

2. Navigate to the project directory:
   ```bash
   cd student-grade-calculator
   ```

3. Compile and run the Java file:
   - Using the command line:
     ```bash
     javac StudentGradeCalculatorSwing.java
     java StudentGradeCalculatorSwing
     ```
   - Or open the project in your IDE and run the `StudentGradeCalculatorSwing` class.

## Usage
1. Launch the application.
2. Enter the number of subjects (e.g., 4) in the "Number of Subjects" field and press Enter.
3. Input the marks for each subject in the dynamically generated fields.
4. Click the "Calculate" button to see the results, including total marks, average percentage, and grade.
5. If an error occurs (e.g., invalid numbers), an error message will be displayed.

## Example
- **Input**: 4 subjects with marks 88, 35, 28, 10
- **Output**:
  - Total Marks: 161.00 / 400
  - Average: 40.25%
  - Grade: F

## Contributing
Contributions are welcome! To contribute:
1. Fork the repository.
2. Create a new branch (`git checkout -b feature-branch`).
3. Make your changes and commit them (`git commit -m "Add new feature"`).
4. Push to the branch (`git push origin feature-branch`).
5. Open a pull request.

## License
This project is licensed under the [MIT License](LICENSE). Feel free to use, modify, and distribute it as per the license terms.
## Acknowledgments
- Inspired by the InternOrbit Level I Task-2 project.
- Built using Java Swing for a responsive GUI.
