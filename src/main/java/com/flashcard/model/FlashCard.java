package com.flashcard.model;

/**
 * Represents a single flashcard with a question and answer.
 */
public class FlashCard {

    private final String question;
    private final String answer;
    private int totalAttempts;
    private int correctAttempts;
    private int consecutiveCorrect;
    private boolean wrongInLastRound;

    /**
     * Constructs a FlashCard with a question and answer.
     *
     * @param question the question side of the card
     * @param answer   the answer side of the card
     */
    public FlashCard(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.totalAttempts = 0;
        this.correctAttempts = 0;
        this.consecutiveCorrect = 0;
        this.wrongInLastRound = false;
    }

    /**
     * Returns the question.
     *
     * @return question string
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Returns the answer.
     *
     * @return answer string
     */
    public String getAnswer() {
        return answer;
    }

    /**
     * Returns total number of attempts for this card.
     *
     * @return total attempts
     */
    public int getTotalAttempts() {
        return totalAttempts;
    }

    /**
     * Returns number of correct attempts for this card.
     *
     * @return correct attempts
     */
    public int getCorrectAttempts() {
        return correctAttempts;
    }

    /**
     * Returns consecutive correct answers count.
     *
     * @return consecutive correct count
     */
    public int getConsecutiveCorrect() {
        return consecutiveCorrect;
    }

    /**
     * Returns whether the card was wrong in the last round.
     *
     * @return true if wrong in last round
     */
    public boolean isWrongInLastRound() {
        return wrongInLastRound;
    }

    /**
     * Sets whether the card was wrong in the last round.
     *
     * @param wrong true if wrong in last round
     */
    public void setWrongInLastRound(boolean wrong) {
        this.wrongInLastRound = wrong;
    }

    /**
     * Records a correct answer for this card.
     */
    public void recordCorrect() {
        totalAttempts++;
        correctAttempts++;
        consecutiveCorrect++;
        wrongInLastRound = false;
    }

    /**
     * Records an incorrect answer for this card.
     */
    public void recordIncorrect() {
        totalAttempts++;
        consecutiveCorrect = 0;
        wrongInLastRound = true;
    }

    /**
     * Resets the consecutive correct counter without affecting totals.
     * Used at the start of a new repetition round.
     */
    public void resetConsecutiveCorrect() {
        consecutiveCorrect = 0;
    }
}
