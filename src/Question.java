
public class Question {

    private String questionText;
    private String[] answerChoices;
    private int correctAnswer;

    public Question(String questionText, String[] answerChoices, int correctAnswer) {
        this.questionText = questionText;
        this.answerChoices = answerChoices;
        this.correctAnswer = correctAnswer;
    }

    public void displayQuestion() {

        System.out.println("\n" + questionText);

        for (int i = 0; i < answerChoices.length; i++) {
            System.out.println((i + 1) + ". " + answerChoices[i]);
        }
    }

    public boolean checkAnswer(int studentAnswer) {
        return studentAnswer == correctAnswer;
    }
}
