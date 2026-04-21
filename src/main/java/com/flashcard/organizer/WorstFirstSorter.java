package com.flashcard.organizer;

import com.flashcard.model.FlashCard;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Organizes flashcards so that the cards with the worst accuracy appear first.
 * Cards with no attempts are treated as worst (0% accuracy).
 */
public class WorstFirstSorter implements CardOrganizer {

    /**
     * Returns cards sorted by ascending accuracy (worst first).
     *
     * @param cards the list of cards to organize
     * @return sorted list with worst cards first
     */
    @Override
    public List<FlashCard> organize(List<FlashCard> cards) {
        List<FlashCard> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparingDouble(this::accuracy));
        return sorted;
    }

    private double accuracy(FlashCard card) {
        if (card.getTotalAttempts() == 0) {
            return 0.0;
        }
        return (double) card.getCorrectAttempts() / card.getTotalAttempts();
    }
}
