import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int choice = 0;
        Quiz quiz = new Quiz();
        boolean quizTaken = false;

        while (choice != 6) {

            System.out.println("\n===== AP CSP STUDY HUB =====");
            System.out.println("1. View Study Topics");
            System.out.println("2. Study Vocabulary");
            System.out.println("3. Practice Flashcards");
            System.out.println("4. Take a Practice Quiz");
            System.out.println("5. View Quiz Score");
            System.out.println("6. Exit");

            System.out.print("\nChoose an option: ");
            choice = input.nextInt();


            if (choice == 1) {

                ArrayList<StudyTopic> topics = new ArrayList<>();

                topics.add(new StudyTopic("Creative Development",
                        "How programs are designed, developed, and tested."));

                topics.add(new StudyTopic("Data",
                        "How computers collect, store, and use information."));

                topics.add(new StudyTopic("Algorithms and Programming",
                        "How code and algorithms are used to solve problems."));

                topics.add(new StudyTopic("Computer Systems and Networks",
                        "How computers communicate and share information."));

                topics.add(new StudyTopic("Impact of Computing",
                        "How computing affects individuals and society."));

                System.out.println("\n===== AP CSP STUDY TOPICS =====");

                for (StudyTopic topic : topics) {
                    topic.displayTopic();
                }
            }


            else if (choice == 2) {

                ArrayList<Flashcard> vocabulary = new ArrayList<>();

                vocabulary.add(new Flashcard("Algorithm",
                        "A set of step-by-step instructions used to solve a problem."));

                vocabulary.add(new Flashcard("Variable",
                        "A named storage location that holds a value."));

                vocabulary.add(new Flashcard("Boolean",
                        "A data type that can only be true or false."));

                vocabulary.add(new Flashcard("List",
                        "A collection of multiple pieces of data stored together."));

                vocabulary.add(new Flashcard("Iteration",
                        "Repeating a set of instructions using a loop."));

                vocabulary.add(new Flashcard("Selection",
                        "Using a condition to decide which code will run."));

                vocabulary.add(new Flashcard("Abstraction",
                        "Removing unnecessary details to make a problem easier to understand."));

                vocabulary.add(new Flashcard("Parameter",
                        "A variable used to receive information in a method."));

                System.out.println("\n===== AP CSP VOCABULARY =====");

                for (Flashcard card : vocabulary) {
                    card.displayTerm();
                    card.revealDefinition();
                }
            }

            else if (choice == 3) {

                System.out.println("\n===== PRACTICE FLASHCARDS =====");

                ArrayList<Flashcard> flashcards = new ArrayList<>();

                flashcards.add(new Flashcard("Algorithm",
                        "A set of step-by-step instructions used to solve a problem."));

                flashcards.add(new Flashcard("Variable",
                        "A named storage location that holds a value."));

                flashcards.add(new Flashcard("Boolean",
                        "A data type that can only be true or false."));

                flashcards.add(new Flashcard("Iteration",
                        "Repeating instructions using a loop."));

                flashcards.add(new Flashcard("Abstraction",
                        "Removing unnecessary details to make something easier to understand."));

                for (Flashcard card : flashcards) {

                    card.displayTerm();

                    System.out.print("Press Enter to reveal the definition.");

                    input.nextLine();
                    input.nextLine();

                    card.revealDefinition();
                }

                System.out.println("\nYou finished the flashcards!");
            }

            else if (choice == 4) {

                quiz.startQuiz(input);
                quizTaken = true;

            }

            else if (choice == 5) {

                System.out.println("\n===== QUIZ SCORE =====");

                if (quizTaken) {
                    System.out.println("Your score: " + quiz.getScore()
                            + "/" + quiz.getTotalQuestions());
                }
                else {
                    System.out.println("You haven't taken a quiz yet!");
                }

            }
            else if (choice == 6) {
                System.out.println("Thank you for using AP CSP Study Hub!");
            }
            else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        input.close();
    }
}
