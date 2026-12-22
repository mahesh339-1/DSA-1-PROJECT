
import java.util.Scanner;

public class ExamDeskModule2 {

    // QUESTION CLASS
    static class Question {
        int id;
        String question;
        String[] options;
        int correctAnswer;

        Question(int id, String question,
                 String[] options, int correctAnswer) {
            this.id = id;
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    // MODULE 2: RECURSION
    static int calculateScore(int index, int[] answers,
                              Question[] questions) {

        // Base condition
        if (index == questions.length) {
            return 0;
        }

        int score = 0;

        // Check answer
        if (answers[index] == questions[index].correctAnswer) {
            score = 1;
        }

        // Recursive call
        return score +
                calculateScore(index + 1, answers, questions);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ADDING QUESTIONS
        Question[] questions = {
            new Question(101,
                "Which language is used in this project?",
                new String[]{"Python", "Java", "C", "HTML"}, 2),

            new Question(102,
                "Which technique searches elements one by one?",
                new String[]{"Binary Search", "Linear Search",
                             "Sorting", "Hashing"}, 2),

            new Question(103,
                "Which concept allows a method to call itself?",
                new String[]{"Looping", "Array", "Recursion",
                             "Searching"}, 3),

            new Question(104,
                "Which data structure can grow dynamically?",
                new String[]{"Fixed Array", "Dynamic Array",
                             "Integer", "Character"}, 2)
        };

        // TAKING STUDENT ANSWERS
        int[] answers = new int[questions.length];

        System.out.println("===== EXAMDESK =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQ" + (i + 1) + ": " +
                               questions[i].question);

            for (int j = 0; j < questions[i].options.length; j++) {
                System.out.println((j + 1) + ". " +
                                   questions[i].options[j]);
            }

            System.out.print("Your answer: ");
            answers[i] = sc.nextInt();
        }

        // CALCULATING SCORE USING RECURSION
        int score = calculateScore(0, answers, questions);

        // DISPLAYING RESULTS
        System.out.println("\n===== EXAM RESULTS =====");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Your Score: " + score);
        System.out.println("========================");

        sc.close();
    }
}
