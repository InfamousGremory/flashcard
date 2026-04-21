package com.flashcard.cli;

import com.flashcard.model.FlashCard;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads flashcards from a text file.
 *
 * <p>File format:
 * Each card is defined by two non-empty lines:
 *   Line 1: Question
 *   Line 2: Answer
 * Cards are separated by a blank line (optional).
 *
 * <p>Example:
 * <pre>
 * What is the capital of France?
 * Paris
 *
 * What is 2 + 2?
 * 4
 * </pre>
 */
public class CardFileReader {

    /**
     * Reads flashcards from the given file path.
     *
     * @param filePath path to the cards file
     * @return list of FlashCard objects
     * @throws IOException if the file cannot be read
     */
    public List<FlashCard> readCards(String filePath) throws IOException {
        List<FlashCard> cards = new ArrayList<>();
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        int i = 0;
        while (i < lines.size()) {
            // Skip blank lines and comment lines
            String trimmed = lines.get(i).trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                i++;
                continue;
            }

            String question = lines.get(i).trim();
            i++;

            // Find the next non-blank, non-comment line as the answer
            while (i < lines.size()
                && (lines.get(i).trim().isEmpty()
                    || lines.get(i).trim().startsWith("#"))) {
                i++;
            }

            if (i < lines.size()) {
                String answer = lines.get(i).trim();
                cards.add(new FlashCard(question, answer));
                i++;
            } else {
                System.err.println("Warning: Card '" + question
                    + "' has no answer and will be skipped.");
            }
        }

        return cards;
    }
}
