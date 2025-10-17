import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int answer;

    Question(String question, String[] options, int answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }

    boolean checkAnswer(int userAnswer) {
        return userAnswer == answer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question("Capital of France?", new String[]{"1) Paris", "2) London", "3) Rome", "4) Berlin"}, 1),
            new Question("5 + 7 = ?", new String[]{"1) 10", "2) 11", "3) 12", "4) 13"}, 3),
            new Question("Which language is Java?", new String[]{"1) Python", "2) C++", "3) Java", "4) Ruby"}, 3)
        };

        int score = 0;

        for (Question q : questions) {
            System.out.println("\n" + q.question);
            for (String option : q.options) {
                System.out.println(option);
            }
            System.out.print("Your answer: ");
            int answer = sc.nextInt();
            if (q.checkAnswer(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong!");
            }
        }

        System.out.println("\nQuiz Over! Your Score: " + score + "/" + questions.length);
        sc.close();
    }
}
