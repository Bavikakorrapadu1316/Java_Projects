package QuizJavaProject;
import java.util.Scanner;

public class Lifeline {

    private boolean used = false;
    private Scanner sc = new Scanner(System.in);

    public boolean isUsed() {
        return used;
    }

    public void useLifeline(int q) {

        used = true;

        System.out.println("Choose Lifeline:");
        System.out.println("1. Audience Poll");
        System.out.println("2. 50-50");

        int choice = sc.nextInt();

        if (choice == 1) {
            showAudiencePoll(q);
        }
        else if (choice == 2) {
            showFiftyFifty(q);
        }
        else {
            System.out.println("Invalid lifeline choice");
            used = false;
        }
    }

    // ---------------- AUDIENCE POLL ----------------
    private void showAudiencePoll(int q) {

        System.out.println("Audience Poll Results:");

        if (q == 1)
            System.out.println("India: 65% | Pakistan: 20% | Australia: 10% | Sri Lanka: 5%");
        else if (q == 2)
            System.out.println("James Gosling: 70% | Dennis Ritchie: 15% | Guido: 10% | Bjarne: 5%");
        else if (q == 3)
            System.out.println("Queue: 60% | Stack: 25% | Tree: 10% | Graph: 5%");
        else if (q == 4)
            System.out.println("Sorted List: 68% | Unsorted: 18% | Graph: 8% | Heap: 6%");
        else if (q == 5)
            System.out.println("O(log n): 72% | O(n): 15% | O(n^2): 8% | O(1): 5%");
        else if (q == 6)
            System.out.println("extends: 66% | super: 18% | this: 10% | static: 6%");
        else if (q == 7)
            System.out.println("Compilation: 64% | Inheritance: 20% | Encapsulation: 10% | Polymorphism: 6%");
        else if (q == 8)
            System.out.println("Quick Sort: 70% | Insertion: 15% | Selection: 10% | Bubble: 5%");
        else if (q == 9)
            System.out.println("Oracle: 75% | Google: 15% | IBM: 6% | Microsoft: 4%");
    }

    // ---------------- 50-50 ----------------
    private void showFiftyFifty(int q) {

        System.out.println("50-50 Options:");

        if (q == 1) System.out.println("India | Pakistan");
        else if (q == 2) System.out.println("James Gosling | Dennis Ritchie");
        else if (q == 3) System.out.println("Queue | Stack");
        else if (q == 4) System.out.println("Sorted List | Unsorted List");
        else if (q == 5) System.out.println("O(log n) | O(n)");
        else if (q == 6) System.out.println("extends | super");
        else if (q == 7) System.out.println("Compilation | Inheritance");
        else if (q == 8) System.out.println("Quick Sort | Insertion");
        else if (q == 9) System.out.println("Oracle | Google");
    }
}
