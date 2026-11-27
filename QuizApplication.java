import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class QuizApplication extends JFrame {
    private final List<Question> questions = new ArrayList<>();
    private int currentQuestion = 0;
    private int score = 0;
    private String studentName = "Student";
    private int[] selectedAnswers;

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel mainPanel = new JPanel(cardLayout);

    private JLabel questionNumberLabel;
    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;
    private JPanel resultPanel;

    public QuizApplication() {
        setTitle("Quiz Application - OOP GUI");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        loadQuestions();
        selectedAnswers = new int[questions.size()];
        resetAnswers();

        mainPanel.add(createWelcomePanel(), "welcome");
        mainPanel.add(createQuizPanel(), "quiz");
        resultPanel = createResultPanel();
        mainPanel.add(resultPanel, "result");

        setContentPane(mainPanel);
        cardLayout.show(mainPanel, "welcome");
    }

    private void loadQuestions() {
        questions.add(new Question(
                "Which language is commonly used to develop Android applications?",
                new String[]{"Java", "HTML", "SQL", "CSS"}, 0));
        questions.add(new Question(
                "Which keyword is used to create a class in Java?",
                new String[]{"method", "class", "object", "new"}, 1));
        questions.add(new Question(
                "Which company originally developed Java?",
                new String[]{"Microsoft", "Apple", "Sun Microsystems", "Google"}, 2));
        questions.add(new Question(
                "Which of these is not an OOP concept?",
                new String[]{"Encapsulation", "Inheritance", "Polymorphism", "Compilation"}, 3));
        questions.add(new Question(
                "Which method is the entry point of a Java application?",
                new String[]{"start()", "main()", "run()", "init()"}, 1));
        questions.add(new Question(
                "Which Swing component is used to create a button?",
                new String[]{"JLabel", "JTextField", "JButton", "JFrame"}, 2));
        questions.add(new Question(
                "Which Java data type is used to store whole numbers?",
                new String[]{"int", "double", "char", "boolean"}, 0));
        questions.add(new Question(
                "Which keyword is used when one class inherits another class?",
                new String[]{"implements", "extends", "inherits", "super"}, 1));
        questions.add(new Question(
                "Which Swing component is suitable for selecting one option from a group?",
                new String[]{"JRadioButton", "JLabel", "JPanel", "JFrame"}, 0));
        questions.add(new Question(
                "Which block is commonly used to handle exceptions in Java?",
                new String[]{"if-else", "for", "try-catch", "switch"}, 2));
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(242, 241, 255));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 20, 10, 20);
        c.gridx = 0;
        c.gridy = 0;

        JLabel title = new JLabel("JAVA QUIZ CHALLENGE");
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(new Color(72, 61, 139));
        panel.add(title, c);

        c.gridy++;
        JLabel subtitle = new JLabel("Test your knowledge of Java and OOP");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(subtitle, c);

        c.gridy++;
        JTextField nameField = new JTextField(22);
        nameField.setFont(new Font("Arial", Font.PLAIN, 16));
        nameField.setBorder(BorderFactory.createTitledBorder("Enter your name"));
        panel.add(nameField, c);

        c.gridy++;
        JButton startButton = new JButton("Start Quiz");
        styleButton(startButton);
        startButton.addActionListener(e -> {
            String enteredName = nameField.getText().trim();
            studentName = enteredName.isEmpty() ? "Student" : enteredName;
            startNewQuiz();
        });
        panel.add(startButton, c);

        c.gridy++;
        JLabel info = new JLabel("10 Multiple-Choice Questions");
        info.setFont(new Font("Arial", Font.ITALIC, 14));
        panel.add(info, c);

        return panel;
    }

    private JPanel createQuizPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(35, 40, 35, 40));
        panel.setBackground(Color.WHITE);

        questionNumberLabel = new JLabel();
        questionNumberLabel.setFont(new Font("Arial", Font.BOLD, 16));
        questionNumberLabel.setForeground(new Color(72, 61, 139));
        panel.add(questionNumberLabel, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20));
        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        center.add(questionLabel);
        center.add(Box.createVerticalStrut(25));

        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 17));
            optionButtons[i].setBackground(Color.WHITE);
            optionButtons[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            optionGroup.add(optionButtons[i]);
            center.add(optionButtons[i]);
            center.add(Box.createVerticalStrut(12));
        }
        panel.add(center, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        styleButton(nextButton);
        nextButton.addActionListener(e -> saveAndContinue());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(Color.WHITE);
        bottom.add(nextButton);
        panel.add(bottom, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(242, 241, 255));
        return panel;
    }

    private void startNewQuiz() {
        currentQuestion = 0;
        score = 0;
        resetAnswers();
        showQuestion();
        cardLayout.show(mainPanel, "quiz");
    }

    private void resetAnswers() {
        for (int i = 0; i < selectedAnswers.length; i++) {
            selectedAnswers[i] = -1;
        }
    }

    private void showQuestion() {
        Question question = questions.get(currentQuestion);
        questionNumberLabel.setText(
                "Question " + (currentQuestion + 1) + " of " + questions.size());
        questionLabel.setText("<html><div style='width:560px'>"
                + question.getText() + "</div></html>");

        optionGroup.clearSelection();
        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText(question.getOptions()[i]);
            optionButtons[i].setSelected(selectedAnswers[currentQuestion] == i);
        }

        nextButton.setText(currentQuestion == questions.size() - 1
                ? "Submit Quiz" : "Next");
    }

    private void saveAndContinue() {
        int selected = -1;
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                selected = i;
                break;
            }
        }

        if (selected == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an answer before continuing.",
                    "Answer Required", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        selectedAnswers[currentQuestion] = selected;

        if (currentQuestion < questions.size() - 1) {
            currentQuestion++;
            showQuestion();
        } else {
            calculateScore();
            showResult();
        }
    }

    private void calculateScore() {
        score = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (selectedAnswers[i] == questions.get(i).getCorrectAnswer()) {
                score++;
            }
        }
    }

    private void showResult() {
        resultPanel.removeAll();

        JPanel content = new JPanel();
        content.setBackground(new Color(242, 241, 255));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("QUIZ COMPLETED!");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(72, 61, 139));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel("Well done, " + studentName + "!");
        name.setFont(new Font("Arial", Font.PLAIN, 20));
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel result = new JLabel("Your Score: " + score + " / " + questions.size());
        result.setFont(new Font("Arial", Font.BOLD, 26));
        result.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel message = new JLabel(score >= 7
                ? "Excellent work!" : "Good effort! Keep practising.");
        message.setFont(new Font("Arial", Font.PLAIN, 17));
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton restartButton = new JButton("Restart Quiz");
        styleButton(restartButton);
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartButton.addActionListener(e -> cardLayout.show(mainPanel, "welcome"));

        content.add(heading);
        content.add(Box.createVerticalStrut(25));
        content.add(name);
        content.add(Box.createVerticalStrut(20));
        content.add(result);
        content.add(Box.createVerticalStrut(15));
        content.add(message);
        content.add(Box.createVerticalStrut(25));
        content.add(restartButton);

        resultPanel.add(content);
        resultPanel.revalidate();
        resultPanel.repaint();
        cardLayout.show(mainPanel, "result");
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(72, 61, 139));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setOpaque(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            QuizApplication app = new QuizApplication();
            app.setVisible(true);
        });
    }
}

class Question {
    private final String text;
    private final String[] options;
    private final int correctAnswer;

    public Question(String text, String[] options, int correctAnswer) {
        this.text = text;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}
