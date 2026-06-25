import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] questions = {

            new Question(
                    "Who developed Java?",
                    "Microsoft",
                    "Sun Microsystems",
                    "Apple",
                    "Google",
                    'B'),

            new Question(
                    "Which keyword creates an object?",
                    "class",
                    "create",
                    "new",
                    "object",
                    'C'),

            new Question(
                    "Java is a?",
                    "Programming Language",
                    "Database",
                    "Browser",
                    "Operating System",
                    'A'),

            new Question(
                    "Entry point of Java?",
                    "start()",
                    "run()",
                    "execute()",
                    "main()",
                    'D'),

            new Question(
                    "Scanner belongs to?",
                    "java.io",
                    "java.net",
                    "java.util",
                    "java.awt",
                    'C'),

            new Question(
                    "Which company owns Java now?",
                    "Oracle",
                    "IBM",
                    "Microsoft",
                    "Amazon",
                    'A'),

            new Question(
                    "Which loop executes at least once?",
                    "for",
                    "while",
                    "do-while",
                    "foreach",
                    'C'),

            new Question(
                    "Size of int in Java?",
                    "8 bit",
                    "16 bit",
                    "32 bit",
                    "64 bit",
                    'C'),

            new Question(
                    "Which collection stores unique elements?",
                    "ArrayList",
                    "LinkedList",
                    "HashSet",
                    "Vector",
                    'C'),

            new Question(
                    "Java supports?",
                    "OOP",
                    "Procedural only",
                    "Assembly",
                    "Machine code",
                    'A')
        };

        int score = 0;

        System.out.println("=================================");
        System.out.println("      JAVA QUIZ APPLICATION");
        System.out.println("=================================");
        System.out.println();

        for (int i = 0; i < questions.length; i++) {

            System.out.println("Question " + (i + 1));
            System.out.println(questions[i].question);

            System.out.println("A. " + questions[i].optionA);
            System.out.println("B. " + questions[i].optionB);
            System.out.println("C. " + questions[i].optionC);
            System.out.println("D. " + questions[i].optionD);

            System.out.print("Your Answer: ");

            char answer =
                    Character.toUpperCase(
                            sc.next().charAt(0));

            if (answer == questions[i].correctAnswer) {
                score++;
            }

            System.out.println();
        }

        double percentage =
                ((double) score / questions.length) * 100;

        System.out.println("=================================");
        System.out.println("             RESULT");
        System.out.println("=================================");

        System.out.println("Total Questions : "
                + questions.length);

        System.out.println("Correct Answers : "
                + score);

        System.out.println("Wrong Answers   : "
                + (questions.length - score));

        System.out.printf("Percentage      : %.2f%%\n",
                percentage);

        if (percentage >= 40) {
            System.out.println("Status          : PASS");
        } else {
            System.out.println("Status          : FAIL");
        }

        System.out.println();
        System.out.println("======== ANSWER KEY ========");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(
                    "Q" + (i + 1)
                            + " -> "
                            + questions[i].correctAnswer);
        }

        System.out.println("============================");

        sc.close();
    }
}