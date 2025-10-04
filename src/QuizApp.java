import java.util.*;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<QuizQuestion> questions = new ArrayList<>();

        questions.add(new QuizQuestion("What are Java loops?",
                new String[]{"Repeating statements", "One-time statements", "Error handling", "None"},
                1));
        questions.add(new QuizQuestion("What is enhanced for-loop?",
                new String[]{"Loop for integers", "For-each loop for collections", "Infinite loop", "None"},
                2));
        questions.add(new QuizQuestion("How do you handle multiple user inputs?",
                new String[]{"Multiple Scanners", "Loop with a single Scanner", "Switch-case", "If-else"},
                2));
        questions.add(new QuizQuestion("How is switch-case different from if-else?",
                new String[]{"More readable for multiple discrete values", "Works only for numbers", "Slower", "None"},
                1));
        questions.add(new QuizQuestion("What are collections in Java?",
                new String[]{"Data structures (lists, sets, maps)", "Database tools", "Primitive types", "None"},
                1));
        questions.add(new QuizQuestion("What is ArrayList?",
                new String[]{"Fixed-size array", "Resizable array (List implementation)", "Linked list", "Set"},
                2));
        questions.add(new QuizQuestion("How to iterate using iterators?",
                new String[]{"Using a while loop with hasNext()/next()", "Using next() and hasNext()", "Using for loop only", "None"},
                2));
        questions.add(new QuizQuestion("What is a Map?",
                new String[]{"Stores key-value pairs", "Sequential list", "Allows duplicates only", "None"},
                1));
        questions.add(new QuizQuestion("How to sort a list?",
                new String[]{"Collections.sort(list)", "list.sort(Comparator)", "Both A and B", "None"},
                3));
        questions.add(new QuizQuestion("How to shuffle elements?",
                new String[]{"Collections.shuffle(list)", "list.random()", "Random class only", "None"},
                1));

        System.out.println("=== Java Developer Quiz ===");
        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            QuizQuestion q = questions.get(i);
            System.out.println("\nQ" + (i+1) + ". " + q.getQuestion());
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) {
                System.out.println("  " + (j+1) + ") " + opts[j]);
            }

            int answer = -1;
            while (true) {
                System.out.print("Enter your answer (1-" + opts.length + "): ");
                String line = sc.nextLine();
                try {
                    answer = Integer.parseInt(line.trim());
                    if (answer >= 1 && answer <= opts.length) break;
                } catch (NumberFormatException e) {}
                System.out.println("Invalid input. Please enter a number between 1 and " + opts.length + ".");
            }

            if (answer == q.getCorrectAnswer()) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.getCorrectAnswer() + ") " 
                    + q.getOptions()[q.getCorrectAnswer() - 1]);
            }
        }

        System.out.println("\nQuiz complete! Your score: " + score + " / " + questions.size());
        sc.close();
    }
}
