import java.util.*;

class Quiz {
    private List<Question> questions = new ArrayList<>();

    public void addQuestion(Question q) {
        questions.add(q);
    }
   public void start(Student student) {
    Scanner sc = new Scanner(System.in);

    for (Question q : questions) {
        q.display();
        System.out.print("Your answer: ");
        String ans = sc.nextLine();

        if (q.checkAnswer(ans)) {
            System.out.println("Correct!");
            student.addScore(1);
        } else {
            System.out.println("Wrong!");
            System.out.println("Correct Answer: " + q.getCorrectAnswer());
        }
    }

    System.out.println("Final Score: " + student.getScore());
}

    
}