package com.flashcard.organizer;

import com.flashcard.model.FlashCard;
import java.util.List;

/**
 * Interface for organizing/sorting flashcards before each round.
 */
public interface CardOrganizer {

    /**
     * Organizes the given list of flashcards and returns a new ordered list.
     *
     * @param cards the list of cards to organize
     * @return a new list of cards in the desired order
     */
    List<FlashCard> organize(List<FlashCard> cards);
}
