class Student extends User {
    private int score;

    public Student(String name) {
        super(name);
        score = 0;
    }

    public void addScore(int marks) {
        score += marks;
    }

    public int getScore() {
        return score;
    }
}