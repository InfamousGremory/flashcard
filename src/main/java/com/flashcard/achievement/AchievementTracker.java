package com.flashcard.achievement;

import com.flashcard.model.FlashCard;
import java.util.ArrayList;
import java.util.List;

/**
 * Tracks and evaluates achievements earned during a flashcard session.
 */
public class AchievementTracker {

    private static final int SPEED_THRESHOLD_SECONDS = 5;
    private static final int REPEAT_THRESHOLD = 5;
    private static final int CONFIDENT_THRESHOLD = 3;

    private final List<String> earnedAchievements = new ArrayList<>();

    /**
     * Checks the SPEED achievement: card answered in under 5 seconds.
     *
     * @param elapsedSeconds time taken to answer
     * @return true if achievement earned
     */
    public boolean checkSpeed(double elapsedSeconds) {
        if (elapsedSeconds < SPEED_THRESHOLD_SECONDS) {
            addAchievement("SPEED: Answered in under 5 seconds!");
            return true;
        }
        return false;
    }

    /**
     * Checks CORRECT achievement: all cards in the last round answered correctly.
     *
     * @param cards list of cards in the round
     * @return true if achievement earned
     */
    public boolean checkCorrect(List<FlashCard> cards) {
        boolean allCorrect = cards.stream().noneMatch(FlashCard::isWrongInLastRound);
        if (allCorrect && !cards.isEmpty()) {
            addAchievement("CORRECT: All cards answered correctly in this round!");
            return true;
        }
        return false;
    }

    /**
     * Checks REPEAT achievement: a card has been answered more than 5 times total.
     *
     * @param card the card to check
     * @return true if achievement earned
     */
    public boolean checkRepeat(FlashCard card) {
        if (card.getTotalAttempts() > REPEAT_THRESHOLD) {
            addAchievement("REPEAT: You've answered '" + card.getQuestion()
                + "' more than 5 times!");
            return true;
        }
        return false;
    }

    /**
     * Checks CONFIDENT achievement: a card has been answered correctly at least 3 times.
     *
     * @param card the card to check
     * @return true if achievement earned
     */
    public boolean checkConfident(FlashCard card) {
        if (card.getCorrectAttempts() >= CONFIDENT_THRESHOLD) {
            addAchievement("CONFIDENT: You've answered '" + card.getQuestion()
                + "' correctly at least 3 times!");
            return true;
        }
        return false;
    }

    private void addAchievement(String achievement) {
        if (!earnedAchievements.contains(achievement)) {
            earnedAchievements.add(achievement);
            System.out.println("\n🏆 Achievement Unlocked: " + achievement);
        }
    }

    /**
     * Returns the list of all earned achievements.
     *
     * @return list of achievement descriptions
     */
    public List<String> getEarnedAchievements() {
        return new ArrayList<>(earnedAchievements);
    }
}
