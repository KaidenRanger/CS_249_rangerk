package edu.rangerk.assign03;

public class GreetingCard {
    private String[] lines;
    private char boundaryChar;
    private static final int WIDTH = 50;

    public GreetingCard(String[] lines, char boundaryChar) {
        setLines(lines);
        this.boundaryChar = boundaryChar;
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
        if (text.length() > 0) {
            text = " " + text + " ";
        }

        int paddingNeeded = WIDTH - text.length();
        int leftPadding = paddingNeeded / 2;
        int rightPadding = paddingNeeded - leftPadding;

        return boundaryChar +
                " ".repeat(leftPadding) +
                text +
                " ".repeat(rightPadding) +
                boundaryChar +
                "\n";
    }

    // This method replaces toString()
    public String formatCard() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < lines.length; i += 5) {
            if (result.length() > 0) {
                result.append("\n"); // separate cards
            }

            int linesLeft = lines.length - i;
            int currentBlockSize = Math.min(5, linesLeft);
            int extraLines = 5 - currentBlockSize;

            // Top border
            result.append(generateBoundaryLine());

            // Card lines
            for (int j = 0; j < currentBlockSize; j++) {
                result.append(generateCenteredLine(lines[i + j]));
            }

            // Fill extra lines if fewer than 5
            for (int j = 0; j < extraLines; j++) {
                result.append(generateCenteredLine(""));
            }

            // Bottom border
            result.append(generateBoundaryLine());
        }

        return result.toString();
    }

}
