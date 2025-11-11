package edu.rangerk.assign03;
public class GreetingCard {
    private String[] lines;
    private char boundaryChar;
    private static final int WIDTH = 50;

    public GreetingCard(String[] lines, char boundaryChar) {
        this.boundaryChar = boundaryChar;
        setLines(lines);
    }

    public char getBoundaryChar() {
        return boundaryChar;
    }

    public String getLines() {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }

    public void setBoundaryChar(char boundaryChar) {
        this.boundaryChar = boundaryChar;
    }

    public void setLines(String[] newLines) {
        this.lines = new String[newLines.length];
        for (int i = 0; i < newLines.length; i++) {
            this.lines[i] = newLines[i];
        }
    }

    public String generateBoundaryLine() {
        return String.valueOf(boundaryChar).repeat(WIDTH) + "\n";
    }

    public String generateCenteredLine(String text) {
        if (text == null) text = "";
        text = " " + text + " "; // add spaces around text
        int totalPadding = WIDTH - 2 - text.length(); // subtract 2 for boundary chars
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;
        return boundaryChar + " ".repeat(leftPadding) + text + " ".repeat(rightPadding) + boundaryChar + "\n";
    }

    public String formatCard() {
        StringBuilder result = new StringBuilder();
        result.append(generateBoundaryLine());
        for (String line : lines) {
            result.append(generateCenteredLine(line));
        }
        result.append(generateBoundaryLine());
        return result.toString();
    }

    public String toString() {
        return formatCard();
    }
}
