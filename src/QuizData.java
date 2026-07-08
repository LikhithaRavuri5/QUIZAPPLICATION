import java.util.ArrayList;

public class QuizData {

    public static ArrayList<Question> getQuestions() {

        ArrayList<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "What does JVM stand for?",
                new String[]{"Java Virtual Machine", "Java Visual Model", "Java Verified Module", "Java Version Manager"},
                0
        ));

        questions.add(new Question(
                "Which keyword is used to create an object in Java?",
                new String[]{"create", "object", "new", "make"},
                2
        ));

        questions.add(new Question(
                "What is the default value of an int in Java?",
                new String[]{"1", "null", "0", "-1"},
                2
        ));

        questions.add(new Question(
                "Which concept hides data inside a class?",
                new String[]{"Inheritance", "Encapsulation", "Polymorphism", "Abstraction"},
                1
        ));

        questions.add(new Question(
                "What does OOP stand for?",
                new String[]{"Object Oriented Programming", "Open Oriented Protocol", "Object Output Program", "None of above"},
                0
        ));

        questions.add(new Question(
                "Which method is the entry point of a Java program?",
                new String[]{"start()", "run()", "main()", "begin()"},
                2
        ));

        questions.add(new Question(
                "What is inheritance in Java?",
                new String[]{"Hiding data", "One class acquiring properties of another", "Creating objects", "None"},
                1
        ));

        questions.add(new Question(
                "Which data type stores true or false in Java?",
                new String[]{"int", "String", "boolean", "char"},
                2
        ));

        questions.add(new Question(
                "What is a constructor in Java?",
                new String[]{"A method that returns value", "A special method called when object is created", "A loop", "None"},
                1
        ));

        questions.add(new Question(
                "Which keyword is used for inheritance in Java?",
                new String[]{"implements", "extends", "inherits", "super"},
                1
        ));

        return questions;
    }
}