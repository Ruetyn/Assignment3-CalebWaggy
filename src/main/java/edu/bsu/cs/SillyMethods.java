package edu.bsu.cs;

public class SillyMethods {
    public boolean didGuess42(int number) {
        return number == 42;
    }

    public String countTo(int number) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i <= number; i++) {
            result.append(i);
            if (i < number) {
                result.append(" ");
            } // end if
        } // end for
        return result.toString();
    }
}
