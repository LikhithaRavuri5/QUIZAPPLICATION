import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class QuizGUI extends JFrame implements ActionListener {

    private ArrayList<Question> questions;
    private int currentQuestion = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JLabel scoreLabel;
    private JLabel questionNumberLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup buttonGroup;
    private JButton nextButton;
    private JPanel mainPanel;

    public QuizGUI() {
        questions = QuizData.getQuestions();
        setupWindow();
        setupComponents();
        loadQuestion();
    }

    private void setupWindow() {
        setTitle("🎯 Java Quiz Application");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(240, 248, 255));
    }

    private void setupComponents() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(70, 130, 180));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("🎯 Java Quiz Application");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        questionNumberLabel = new JLabel("Question 1 of 10");
        questionNumberLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        questionNumberLabel.setForeground(Color.WHITE);
        questionNumberLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(questionNumberLabel, BorderLayout.EAST);

        // Question Panel
        JPanel questionPanel = new JPanel(new BorderLayout());
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 130, 180), 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        questionLabel = new JLabel("<html><body style='width: 550px'>Question loads here</body></html>");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        questionLabel.setForeground(new Color(30, 30, 30));
        questionPanel.add(questionLabel, BorderLayout.CENTER);

        // Options Panel
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 5, 10));
        optionsPanel.setBackground(new Color(240, 248, 255));
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        optionButtons = new JRadioButton[4];
        buttonGroup = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 14));
            optionButtons[i].setBackground(new Color(240, 248, 255));
            optionButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            buttonGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(240, 248, 255));

        scoreLabel = new JLabel("Score: 0 / 10");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));
        scoreLabel.setForeground(new Color(70, 130, 180));

        nextButton = new JButton("Next Question →");
        nextButton.setFont(new Font("Arial", Font.BOLD, 14));
        nextButton.setBackground(new Color(70, 130, 180));
        nextButton.setForeground(Color.WHITE);
        nextButton.setBorderPainted(false);
        nextButton.setFocusPainted(false);
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nextButton.setPreferredSize(new Dimension(180, 40));
        nextButton.addActionListener(this);

        bottomPanel.add(scoreLabel, BorderLayout.WEST);
        bottomPanel.add(nextButton, BorderLayout.EAST);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.setBackground(new Color(240, 248, 255));
        centerPanel.add(questionPanel, BorderLayout.NORTH);
        centerPanel.add(optionsPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void loadQuestion() {
        if (currentQuestion < questions.size()) {
            Question q = questions.get(currentQuestion);
            questionLabel.setText("<html><body style='width: 550px'>" +
                    "Q" + (currentQuestion + 1) + ": " + q.getQuestionText() +
                    "</body></html>");

            questionNumberLabel.setText("Question " + (currentQuestion + 1) + " of " + questions.size());

            String[] options = q.getOptions();
            String[] labels = {"A. ", "B. ", "C. ", "D. "};
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(labels[i] + options[i]);
                optionButtons[i].setForeground(new Color(30, 30, 30));
                optionButtons[i].setBackground(new Color(240, 248, 255));
            }
            buttonGroup.clearSelection();

            if (currentQuestion == questions.size() - 1) {
                nextButton.setText("Submit Quiz ✓");
            } else {
                nextButton.setText("Next Question →");
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int selectedOption = -1;

        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selectedOption = i;
                break;
            }
        }

        if (selectedOption == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an answer!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Question q = questions.get(currentQuestion);
        if (selectedOption == q.getCorrectAnswer()) {
            score++;
            optionButtons[selectedOption].setForeground(new Color(0, 150, 0));
            JOptionPane.showMessageDialog(this, "✅ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            optionButtons[selectedOption].setForeground(Color.RED);
            String correctOption = q.getOptions()[q.getCorrectAnswer()];
            JOptionPane.showMessageDialog(this,
                    "❌ Wrong! Correct answer: " + correctOption,
                    "Result",
                    JOptionPane.ERROR_MESSAGE);
        }

        scoreLabel.setText("Score: " + score + " / " + questions.size());
        currentQuestion++;

        if (currentQuestion >= questions.size()) {
            showResult();
        } else {
            loadQuestion();
        }
    }

    private void showResult() {
        double percentage = (score * 100.0) / questions.size();
        String grade;
        String message;

        if (percentage >= 90) {
            grade = "A+ 🏆";
            message = "Outstanding! You're a Java Expert!";
        } else if (percentage >= 70) {
            grade = "B+ 😊";
            message = "Great job! Keep it up!";
        } else if (percentage >= 50) {
            grade = "C 📚";
            message = "Good effort! Keep practicing!";
        } else {
            grade = "F 💪";
            message = "Don't give up! Practice more!";
        }

        String result = "Quiz Completed!\n\n" +
                "Your Score: " + score + " / " + questions.size() + "\n" +
                "Percentage: " + String.format("%.1f", percentage) + "%\n" +
                "Grade: " + grade + "\n\n" +
                message + "\n\n" +
                "Click OK to play again!";

        int option = JOptionPane.showConfirmDialog(this,
                result, "Quiz Result", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            currentQuestion = 0;
            score = 0;
            scoreLabel.setText("Score: 0 / " + questions.size());
            loadQuestion();
        } else {
            System.exit(0);
        }
    }
}