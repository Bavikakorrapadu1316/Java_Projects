package QuizJavaProject;
import java.util.Scanner;

public class QuizApp {

    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.println("\nWelcome"+ name);
        System.out.println("Quiz Started!\n");
        Questions ques = new Questions();
        Lifeline life = new Lifeline();

        int qNo = 1;
        int reward = 0;

        boolean lifelineActive = false; // ⭐ FIX FLAG

        while (qNo <= 10) {

            // ⭐ Do NOT reprint question after lifeline
            if (!lifelineActive) {
                ques.showQuestion(qNo);
            }
            lifelineActive = false;

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            // ---------------- LIFELINE ----------------
            if (choice == 5) {

                if (qNo == 10 || life.isUsed()) {
                    System.out.println(RED + "Lifeline not available" + RESET);
                    continue;
                }

                life.useLifeline(qNo);
                lifelineActive = true; // ⭐ prevent question reprint
                continue;
            }

            // ---------------- ANSWER CHECK ----------------
            if (ques.checkAnswer(qNo, choice)) {
                reward = qNo * 250;
                System.out.println(GREEN + name +
                        " It is correct answer you rewarded with " + reward + RESET);
                qNo++;
            } else {
                System.out.println(RED + "Wrong answer! You are elminated." + RESET);
                return;
            }
        }
        System.out.println(GREEN + "Congratulations! You won the Quiz");
        sc.close();
    }
}
