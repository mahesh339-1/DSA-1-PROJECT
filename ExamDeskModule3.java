
public class ExamDeskModule3 {

    // QUESTION CLASS
    static class Question {
        int id;
        String question;

        Question(int id, String question) {
            this.id = id;
            this.question = question;
        }
    }

    // MODULE 3: DYNAMIC ARRAY
    static class DynamicArray {

        Question[] data = new Question[2];
        int size = 0;

        // ADD QUESTION
        void add(Question q) {

            // CHECK IF ARRAY IS FULL
            if (size == data.length) {

                // CREATE NEW ARRAY WITH DOUBLE CAPACITY
                Question[] newData =
                        new Question[data.length * 2];

                // COPY OLD ELEMENTS
                for (int i = 0; i < size; i++) {
                    newData[i] = data[i];
                }

                // UPDATE ARRAY
                data = newData;
            }

            // INSERT NEW QUESTION
            data[size++] = q;
        }

        // DISPLAY QUESTIONS
        void display() {

            for (int i = 0; i < size; i++) {
                System.out.println(
                        data[i].id + " - " + data[i].question);
            }
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        DynamicArray questions = new DynamicArray();

        // ADDING QUESTIONS
        questions.add(new Question(101, "What is Java?"));
        questions.add(new Question(102, "What is Linear Search?"));
        questions.add(new Question(103, "What is Recursion?"));
        questions.add(new Question(104, "What is Dynamic Array?"));

        // DISPLAYING QUESTIONS
        System.out.println("===== EXAMDESK QUESTIONS =====");

        questions.display();

        System.out.println("Total Questions: " + questions.size);
        System.out.println("Array Capacity: " + questions.data.length);
    }
}
