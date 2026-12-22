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

// MODULE 1: LINEAR SEARCH
static Question searchQuestion(DynamicArray questions, int id) {

    for (int i = 0; i < questions.size; i++) {

        if (questions.data[i].id == id) {
            return questions.data[i];
        }
    }

    return null;
}