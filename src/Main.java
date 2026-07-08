import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                QuizGUI quiz = new QuizGUI();
                quiz.setVisible(true);
            }
        });
    }
}