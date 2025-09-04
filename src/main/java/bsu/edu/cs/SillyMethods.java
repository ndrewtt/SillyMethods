package bsu.edu.cs;

public class SillyMethods {
    public boolean didGuess42(int answer) {
       return answer == 42;
    }

    public String countTo(int limit) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i <= limit; i++) {
            result.append(i);
            if (i < limit) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}
