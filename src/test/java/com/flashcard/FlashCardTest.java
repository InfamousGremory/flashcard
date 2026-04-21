package com.flashcard;

import com.flashcard.model.FlashCard;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FlashCardTest {

    @Test
    void testInitialState() {
        FlashCard card = new FlashCard("Q", "A");
        assertEquals("Q", card.getQuestion());
        assertEquals("A", card.getAnswer());
        assertEquals(0, card.getTotalAttempts());
        assertEquals(0, card.getCorrectAttempts());
        assertEquals(0, card.getConsecutiveCorrect());
        assertFalse(card.isWrongInLastRound());
    }

    @Test
    void testRecordCorrect() {
        FlashCard card = new FlashCard("Q", "A");
        card.recordCorrect();
        assertEquals(1, card.getTotalAttempts());
        assertEquals(1, card.getCorrectAttempts());
        assertEquals(1, card.getConsecutiveCorrect());
        assertFalse(card.isWrongInLastRound());
    }

    @Test
    void testRecordIncorrect() {
        FlashCard card = new FlashCard("Q", "A");
        card.recordCorrect();
        card.recordIncorrect();
        assertEquals(2, card.getTotalAttempts());
        assertEquals(1, card.getCorrectAttempts());
        assertEquals(0, card.getConsecutiveCorrect());
        assertTrue(card.isWrongInLastRound());
    }

    @Test
    void testConsecutiveCorrectResetsOnIncorrect() {
        FlashCard card = new FlashCard("Q", "A");
        card.recordCorrect();
        card.recordCorrect();
        assertEquals(2, card.getConsecutiveCorrect());
        card.recordIncorrect();
        assertEquals(0, card.getConsecutiveCorrect());
    }
}
