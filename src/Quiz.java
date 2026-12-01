
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {

    private ArrayList<Question> questions;
    private int score;

    public Quiz() {

        questions = new ArrayList<>();
        score = 0;

        questions.add(new Question(
                "What is an algorithm?",
                new String[]{
                        "A type of computer",
                        "A set of step-by-step instructions",
                        "A programming language",
                        "A computer network"
                },
                2
        ));

        questions.add(new Question(
                "Which data type stores true or false?",
                new String[]{
                        "String",
                        "Integer",
                        "Boolean",
                        "Double"
                },
                3
        ));

        questions.add(new Question(
                "What is iteration?",
                new String[]{
                        "Repeating instructions",
                        "Deleting information",
                        "Creating a variable",
                        "Storing data"
                },
                1
        ));

        questions.add(new Question(
                "What is a variable?",
                new String[]{
                        "A type of loop",
                        "A storage location for a value",
                        "A computer network",
                        "An algorithm"
                },
                2
        ));

        questions.add(new Question(
                "What is abstraction?",
                new String[]{
                        "Adding unnecessary details",
                        "Repeating code",
                        "Removing unnecessary details",
                        "Changing a variable"
                },
                3
        ));
    }

    public void startQuiz(Scanner input) {

        score = 0;

        System.out.println("\n===== AP CSP PRACTICE QUIZ =====");

        for (Question question : questions) {

            question.displayQuestion();

            System.out.print("Your answer (1-4): ");
            int answer = input.nextInt();

            if (question.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect!");
            }
        }

        System.out.println("\n===== QUIZ COMPLETE =====");
        System.out.println("Your score: " + score + "/" + questions.size());
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return questions.size();
    }
}
