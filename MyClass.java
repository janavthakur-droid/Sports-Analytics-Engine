import java.util.ArrayList;
import java.util.Scanner;

class Question {
    private String prompt;
    private ArrayList<String> options;
    private int correctOptionIndex;

    public Question(String prompt, ArrayList<String> options, int correctOptionIndex) {
        this.prompt = prompt;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    public String getPrompt() { 
        return prompt; 
    }
    public ArrayList<String> getOptions() { 
        return options; 
    }
    public int getCorrectOptionIndex() { 
        return correctOptionIndex; 
    }

    public boolean isCorrect(int userChoice) {
        return (userChoice - 1) == correctOptionIndex;
    }
}



// ==========================================
// 2. STATE MANAGEMENT
// ==========================================
class Player {
    private String username;
    private int score;
    private int totalQuestionsAttempted;

    public Player(String username) {
        this.username = username;
        this.score = 0;
        this.totalQuestionsAttempted = 0;
    }

    public void incrementScore() { 
        this.score++;
    }
    public void incrementAttempts() { 
        this.totalQuestionsAttempted++;
    }
    public String getUsername() {
        return username; 
    }
    public int getScore() { 
        return score; 
    }

    public double calculateAccuracy() {
        if (totalQuestionsAttempted == 0) return 0.0;
        return ((double) score / totalQuestionsAttempted) * 100;
    }
}

// ==========================================
// 3. EXECUTION ENGINE
// ==========================================
public class MyClass { 
    private ArrayList<Question> database;
    private Player currentPlayer;
    private Scanner scanner;

    public MyClass() {
        this.database = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        initializeDatabase();
    }

    private void initializeDatabase() {
        ArrayList<String> opts1 = new ArrayList<>();
        opts1.add("10 Yards"); opts1.add("20 Yards"); opts1.add("33 Yards"); opts1.add("35 Yards");
        database.add(new Question("In the NFL, what yard line is the ball snapped from for a standard 50-yard field goal attempt?", opts1, 2));

        ArrayList<String> opts2 = new ArrayList<>();
        opts2.add("Points Per Reception"); opts2.add("Passing Percentage Ratio"); opts2.add("Player Performance Rating"); opts2.add("Post-Possession Recovery");
        database.add(new Question("In fantasy football, what does the common scoring acronym 'PPR' stand for?", opts2, 0));

        ArrayList<String> opts3 = new ArrayList<>();
        opts3.add("3 WR, 1 Flex"); opts3.add("2 WR, 2 Flex"); opts3.add("4 WR, 0 Flex"); opts3.add("2 WR, 1 Flex");
        database.add(new Question("Which starting roster format maximizes depth-chart flexibility for wide receivers?", opts3, 0));
    }

    public void startSession() {
        System.out.println("=================================================");
        System.out.println("  APPLIED SPORTS ANALYTICS & TRIVIA ENGINE V1.0  ");
        System.out.println("=================================================");
        System.out.print("Enter Analyst Username: ");
        String name = scanner.nextLine();
        this.currentPlayer = new Player(name);

        System.out.println("\nWelcome, " + currentPlayer.getUsername() + ". Initializing evaluation pipeline...\n");

        for (Question q : database) {
            System.out.println(q.getPrompt());
            ArrayList<String> options = q.getOptions();
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ") " + options.get(i));
            }

            int userSelection = getValidatedInput(1, options.size());
            currentPlayer.incrementAttempts();

            if (q.isCorrect(userSelection)) {
                System.out.println("Correct. Metric verified.\n");
                currentPlayer.incrementScore();
            } else {
                System.out.println("Incorrect. Correct Option was: " + (q.getCorrectOptionIndex() + 1) + ") " + options.get(q.getCorrectOptionIndex()) + "\n");
            }
        }

        terminateAndReport();
    }

    private int getValidatedInput(int min, int max) {
        int choice = -1;
        while (true) {
            System.out.print("Select choice (" + min + "-" + max + "): ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                if (choice >= min && choice <= max) {
                    break;
                } else {
                    System.out.println("Bounds Error: Selection must be within range.");
                }
            } else {
                System.out.println("DataType Error: Integer expected. Parsing aborted.");
                scanner.next(); 
            }
        }
        return choice;
    }

    private void terminateAndReport() {
        System.out.println("=================================================");
        System.out.println("               SESSION SUMMARY REPORT            ");
        System.out.println("=================================================");
        System.out.println("Analyst: " + currentPlayer.getUsername());
        System.out.println("Verified Metrics: " + currentPlayer.getScore() + " / " + database.size());
        
        double accuracy = currentPlayer.calculateAccuracy();
        System.out.println("Data Accuracy Rating: " + accuracy + "%");
        
        System.out.println("=================================================");
        scanner.close();
    }

    
    public static void main(String[] args) {
        MyClass app = new MyClass();
        app.startSession();
    }
}



