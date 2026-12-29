<<<<<<< HEAD

import java.util.Scanner;

public class ExamDesk {

    // Question Class
    static class Question {
        int id;
        String question;
        String[] options;
        int correctAnswer;

        Question(int id, String question, String[] options,
                 int correctAnswer) {
            this.id = id;
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    // MODULE 3: Dynamic Array
    static class DynamicArray {
        Question[] data = new Question[2];
        int size = 0;

        void add(Question q) {

            if (size == data.length) {
                Question[] newData =
                        new Question[data.length * 2];

                for (int i = 0; i < size; i++) {
                    newData[i] = data[i];
                }

                data = newData;
            }

            data[size++] = q;
        }
    }

    // MODULE 1: Linear Search
    static Question searchQuestion(DynamicArray questions, int id) {

        for (int i = 0; i < questions.size; i++) {

            if (questions.data[i].id == id) {
                return questions.data[i];
            }
        }

        return null;
    }

    // MODULE 2: Recursion
    static int calculateScore(int index, int[] answers,
                              DynamicArray questions) {

        if (index == questions.size) {
            return 0;
        }

        int score = 0;

        if (answers[index] ==
                questions.data[index].correctAnswer) {
            score = 1;
        }

        return score +
                calculateScore(index + 1, answers, questions);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DynamicArray questions = new DynamicArray();

        // Adding Questions
        questions.add(new Question(
                101,
                "Which language is used in this project?",
                new String[]{"Python", "Java", "C", "HTML"},
                2
        ));

        questions.add(new Question(
                102,
                "Which technique searches elements one by one?",
                new String[]{"Binary Search", "Linear Search",
                        "Sorting", "Hashing"},
                2
        ));

        questions.add(new Question(
                103,
                "Which concept allows a method to call itself?",
                new String[]{"Looping", "Array", "Recursion",
                        "Searching"},
                3
        ));

        questions.add(new Question(
                104,
                "Which data structure can grow dynamically?",
                new String[]{"Fixed Array", "Dynamic Array",
                        "Integer", "Character"},
                2
        ));

        // ExamDesk Menu
        System.out.println("================================");
        System.out.println("       WELCOME TO EXAMDESK");
        System.out.println("================================");

        System.out.println("1. Start Exam");
        System.out.println("2. Search Question");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Start Exam
        if (choice == 1) {

            int[] answers = new int[questions.size];

            System.out.println("\nStarting Examination...\n");

            for (int i = 0; i < questions.size; i++) {

                Question q = questions.data[i];

                System.out.println("Q" + (i + 1) + ": " +
                        q.question);

                for (int j = 0; j < q.options.length; j++) {

                    System.out.println((j + 1) + ". " +
                            q.options[j]);
                }

                System.out.print("Your answer: ");
                answers[i] = sc.nextInt();

                System.out.println();
            }

            // Calculate Score using Recursion
            int score = calculateScore(0, answers, questions);

            System.out.println("================================");
            System.out.println("          EXAM RESULTS");
            System.out.println("================================");

            System.out.println("Total Questions: " +
                    questions.size);

            System.out.println("Your Score: " + score);

            System.out.println("================================");
        }

        // Search Question
        else if (choice == 2) {

            System.out.print("Enter Question ID: ");
            int id = sc.nextInt();

            Question found = searchQuestion(questions, id);

            if (found != null) {

                System.out.println("\nQuestion Found:");
                System.out.println(found.question);

            } else {

                System.out.println("Question Not Found!");
            }
        }

        else {

            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
=======

import java.util.Scanner;

public class ExamDesk {

    // Question Class
    static class Question {
        int id;
        String question;
        String[] options;
        int correctAnswer;

        Question(int id, String question, String[] options,
                 int correctAnswer) {
            this.id = id;
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    // MODULE 3: Dynamic Array
    static class DynamicArray {
        Question[] data = new Question[2];
        int size = 0;

        void add(Question q) {

            if (size == data.length) {
                Question[] newData =
                        new Question[data.length * 2];

                for (int i = 0; i < size; i++) {
                    newData[i] = data[i];
                }

                data = newData;
            }

            data[size++] = q;
        }
    }

    // MODULE 1: Linear Search
    static Question searchQuestion(DynamicArray questions, int id) {

        for (int i = 0; i < questions.size; i++) {

            if (questions.data[i].id == id) {
                return questions.data[i];
            }
        }

        return null;
    }

    // MODULE 2: Recursion
    static int calculateScore(int index, int[] answers,
                              DynamicArray questions) {

        if (index == questions.size) {
            return 0;
        }

        int score = 0;

        if (answers[index] ==
                questions.data[index].correctAnswer) {
            score = 1;
        }

        return score +
                calculateScore(index + 1, answers, questions);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DynamicArray questions = new DynamicArray();

        // Adding Questions
        questions.add(new Question(
                101,
                "Which language is used in this project?",
                new String[]{"Python", "Java", "C", "HTML"},
                2
        ));

        questions.add(new Question(
                102,
                "Which technique searches elements one by one?",
                new String[]{"Binary Search", "Linear Search",
                        "Sorting", "Hashing"},
                2
        ));

        questions.add(new Question(
                103,
                "Which concept allows a method to call itself?",
                new String[]{"Looping", "Array", "Recursion",
                        "Searching"},
                3
        ));

        questions.add(new Question(
                104,
                "Which data structure can grow dynamically?",
                new String[]{"Fixed Array", "Dynamic Array",
                        "Integer", "Character"},
                2
        ));

        // ExamDesk Menu
        System.out.println("================================");
        System.out.println("       WELCOME TO EXAMDESK");
        System.out.println("================================");

        System.out.println("1. Start Exam");
        System.out.println("2. Search Question");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        // Start Exam
        if (choice == 1) {

            int[] answers = new int[questions.size];

            System.out.println("\nStarting Examination...\n");

            for (int i = 0; i < questions.size; i++) {

                Question q = questions.data[i];

                System.out.println("Q" + (i + 1) + ": " +
                        q.question);

                for (int j = 0; j < q.options.length; j++) {

                    System.out.println((j + 1) + ". " +
                            q.options[j]);
                }

                System.out.print("Your answer: ");
                answers[i] = sc.nextInt();

                System.out.println();
            }

            // Calculate Score using Recursion
            int score = calculateScore(0, answers, questions);

            System.out.println("================================");
            System.out.println("          EXAM RESULTS");
            System.out.println("================================");

            System.out.println("Total Questions: " +
                    questions.size);

            System.out.println("Your Score: " + score);

            System.out.println("================================");
        }

        // Search Question
        else if (choice == 2) {

            System.out.print("Enter Question ID: ");
            int id = sc.nextInt();

            Question found = searchQuestion(questions, id);

            if (found != null) {

                System.out.println("\nQuestion Found:");
                System.out.println(found.question);

            } else {

                System.out.println("Question Not Found!");
            }
        }

        else {

            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
>>>>>>> ea7d9799f60092e18b69d1b2231b0b54e51a876f
