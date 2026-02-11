package QuizJavaProject;
public class Questions {

    public void showQuestion(int q) {

        if (q == 1) {
            print("1.First T20 World Cup winner?", 
                  "Australia", "India", "Pakistan", "Sri Lanka");
        } else if (q == 2) {
            print("2.Creator of Java?", 
                  "Dennis Ritchie", "James Gosling", "Guido", "Bjarne");
        } else if (q == 3) {
            print("3.FIFO data structure?", 
                  "Stack", "Queue", "Tree", "Graph");
        } else if (q == 4) {
            print("4.Binary search works on?", 
                  "Sorted list", "Unsorted list", "Graph", "Heap");
        } else if (q == 5) {
            print("5.Inheritance keyword in Java?", 
                  "this", "super", "extends", "static");
        } else if (q == 6) {
            print("6.Which is not OOP concept?", 
                  "Encapsulation", "Polymorphism", "Compilation", "Inheritance");
        } else if (q == 7) {
            print("7.JVM executes?", 
                  "Source code", "Bytecode", "Assembly", "Machine code");
        } else if (q == 8) {
            print("8.Best average sorting?", 
                  "Bubble", "Selection", "Quick", "Insertion");
        } else if (q == 9) {
            print("9.Java owned by?", 
                  "Microsoft", "Oracle", "Google", "IBM");
        } else if (q == 10) {
            printFinal("10.JVM stands for?",
                       "Java Virtual Machine", "Java Variable Method",
                       "Joint VM", "Java Mode");
        }
    }

    private void print(String q, String a, String b, String c, String d) {
        System.out.println(q);
        System.out.println("1. " + a);
        System.out.println("2. " + b);
        System.out.println("3. " + c);
        System.out.println("4. " + d);
        System.out.println("5. Lifeline");
    }

    private void printFinal(String q, String a, String b, String c, String d) {
        System.out.println(q);
        System.out.println("1. " + a);
        System.out.println("2. " + b);
        System.out.println("3. " + c);
        System.out.println("4. " + d);
    }

    public boolean checkAnswer(int q, int ans) {

        if (q == 1 && ans == 2) return true;
        else if (q == 2 && ans == 2) return true;
        else if (q == 3 && ans == 2) return true;
        else if (q == 4 && ans == 1) return true;
        else if (q == 5 && ans == 3) return true;
        else if (q == 6 && ans == 3) return true;
        else if (q == 7 && ans == 2) return true;
        else if (q == 8 && ans == 3) return true;
        else if (q == 9 && ans == 2) return true;
        else if (q == 10 && ans == 1) return true;

        return false;
    }
}

 