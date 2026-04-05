abstract class Question {
    protected String questionText;

    public Question(String questionText) {
        this.questionText = questionText;
    }

    public abstract void display();
    public abstract boolean checkAnswer(String answer);

    // NEW METHOD
    public abstract String getCorrectAnswer();
}