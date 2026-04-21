package com.flashcard.organizer;

import com.flashcard.model.FlashCard;
import java.util.ArrayList;
import java.util.List;

/**
 * Organizes flashcards so that cards answered incorrectly in the previous round
 * appear first, while preserving the relative order within each group.
 */
public class RecentMistakesFirstSorter implements CardOrganizer {

    /**
     * Returns cards with recent mistakes first, preserving internal relative order
     * within the wrong and correct groups.
     *
     * @param cards the list of cards to organize
     * @return sorted list with recently wrong cards first
     */
    @Override
    public List<FlashCard> organize(List<FlashCard> cards) {
        List<FlashCard> recentMistakes = new ArrayList<>();
        List<FlashCard> others = new ArrayList<>();

        for (FlashCard card : cards) {
            if (card.isWrongInLastRound()) {
                recentMistakes.add(card);
            } else {
                others.add(card);
            }
        }

        List<FlashCard> result = new ArrayList<>();
        result.addAll(recentMistakes);
        result.addAll(others);
        return result;
    }
}
