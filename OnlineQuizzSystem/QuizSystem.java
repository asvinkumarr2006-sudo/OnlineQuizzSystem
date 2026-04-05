public class QuizSystem {
    public static void main(String[] args) {

        Quiz quiz = new Quiz();

        // Question 1
        quiz.addQuestion(new MCQQuestion(
                "Which language is OOP?",
                new String[]{"Java", "Python", "C++", "Ruby"},
                "Java"
        ));

        // Question 2
        quiz.addQuestion(new MCQQuestion(
                "Which is not a programming language?",
                new String[]{"HTML", "Java", "Python", "C++"},
                "HTML"
        ));

        // Question 3
        quiz.addQuestion(new MCQQuestion(
                "Which keyword is used for inheritance in Java?",
                new String[]{"this", "super", "extends", "implements"},
                "extends"
        ));

        // Question 4
        quiz.addQuestion(new MCQQuestion(
                "Which method is entry point of Java program?",
                new String[]{"start()", "main()", "run()", "init()"},
                "main()"
        ));

        // Question 5
        quiz.addQuestion(new MCQQuestion(
                "Which concept hides data?",
                new String[]{"Inheritance", "Polymorphism", "Encapsulation", "Abstraction"},
                "Encapsulation"
        ));

        // Question 6
        quiz.addQuestion(new MCQQuestion(
                "Which company developed Java?",
                new String[]{"Microsoft", "Apple", "Sun Microsystems", "Google"},
                "Sun Microsystems"
        ));

        // Question 7
        quiz.addQuestion(new MCQQuestion(
                "Which symbol is used for comments in Java?",
                new String[]{"//", "#", "<!-- -->", "**"},
                "//"
        ));

        // Question 8
        quiz.addQuestion(new MCQQuestion(
                "Which data type is used for decimal numbers?",
                new String[]{"int", "char", "float", "boolean"},
                "float"
        ));

        // Question 9
        quiz.addQuestion(new MCQQuestion(
                "Which loop is guaranteed to execute at least once?",
                new String[]{"for", "while", "do-while", "none"},
                "do-while"
        ));

        // Question 10
        quiz.addQuestion(new MCQQuestion(
                "Which keyword is used to create object?",
                new String[]{"class", "new", "object", "create"},
                "new"
        ));

        Student student = new Student("Arun");

        quiz.start(student);
    }
}