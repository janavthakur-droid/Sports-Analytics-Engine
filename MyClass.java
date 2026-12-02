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

    public String getPrompt() { return prompt; }
    public ArrayList<String> getOptions() { return options; }
    public int getCorrectOptionIndex() { return correctOptionIndex; }

    public boolean isCorrect(int userChoice) {
        return (userChoice - 1) == correctOptionIndex;
    }
}

