class MCQQuestion extends Question {
    private String[] options;
    private String correctAnswer;

    public MCQQuestion(String questionText, String[] options, String correctAnswer) {
        super(questionText);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void display() {
        System.out.println(questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correctAnswer);
    }
    public String getCorrectAnswer() {
    return correctAnswer;
}
}