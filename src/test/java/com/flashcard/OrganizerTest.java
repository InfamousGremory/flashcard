package com.flashcard;

import com.flashcard.model.FlashCard;
import com.flashcard.organizer.RecentMistakesFirstSorter;
import com.flashcard.organizer.WorstFirstSorter;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrganizerTest {

    @Test
    void testRecentMistakesFirstSorterPutsWrongCardsFirst() {
        FlashCard good = new FlashCard("Good Q", "Good A");
        FlashCard bad = new FlashCard("Bad Q", "Bad A");
        good.setWrongInLastRound(false);
        bad.setWrongInLastRound(true);

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        List<FlashCard> result = sorter.organize(Arrays.asList(good, bad));

        assertEquals(bad, result.get(0));
        assertEquals(good, result.get(1));
    }

    @Test
    void testRecentMistakesFirstSorterPreservesRelativeOrder() {
        FlashCard bad1 = new FlashCard("Bad1", "A");
        FlashCard bad2 = new FlashCard("Bad2", "A");
        FlashCard good1 = new FlashCard("Good1", "A");
        FlashCard good2 = new FlashCard("Good2", "A");

        bad1.setWrongInLastRound(true);
        bad2.setWrongInLastRound(true);

        RecentMistakesFirstSorter sorter = new RecentMistakesFirstSorter();
        List<FlashCard> result = sorter.organize(Arrays.asList(good1, bad1, good2, bad2));

        assertEquals(bad1, result.get(0));
        assertEquals(bad2, result.get(1));
        assertEquals(good1, result.get(2));
        assertEquals(good2, result.get(3));
    }

    @Test
    void testWorstFirstSorterOrdersByAccuracy() {
        FlashCard best = new FlashCard("Best", "A");
        FlashCard worst = new FlashCard("Worst", "A");

        best.recordCorrect();
        best.recordCorrect();
        worst.recordIncorrect();
        worst.recordIncorrect();

        WorstFirstSorter sorter = new WorstFirstSorter();
        List<FlashCard> result = sorter.organize(Arrays.asList(best, worst));

        assertEquals(worst, result.get(0));
        assertEquals(best, result.get(1));
    }

    @Test
    void testWorstFirstSorterNoAttemptsFirsts() {
        FlashCard noAttempts = new FlashCard("New", "A");
        FlashCard hasAttempts = new FlashCard("Old", "A");
        hasAttempts.recordCorrect();

        WorstFirstSorter sorter = new WorstFirstSorter();
        List<FlashCard> result = sorter.organize(Arrays.asList(hasAttempts, noAttempts));

        assertEquals(noAttempts, result.get(0));
    }
}
