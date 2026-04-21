package com.flashcard.cli;

import com.flashcard.achievement.AchievementTracker;
import com.flashcard.model.FlashCard;
import com.flashcard.organizer.CardOrganizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Manages a flashcard study session, including rounds, scoring, and achievements.
 */
public class FlashCardSession {

    private final List<FlashCard> allCards;
    private final CardOrganizer organizer;
    private final int repetitions;
    private final boolean invertCards;
    private final AchievementTracker achievementTracker;
    private final Scanner scanner;

    /**
     * Constructs a FlashCardSession.
     *
     * @param cards       the list of cards to study
     * @param organizer   the organizer to use for ordering cards
     * @param repetitions number of correct answers required per card
     * @param invertCards if true, swaps question and answer
     */
    public FlashCardSession(
        List<FlashCard> cards,
        CardOrganizer organizer,
        int repetitions,
        boolean invertCards
    ) {
        this.allCards = new ArrayList<>(cards);
        this.organizer = organizer;
        this.repetitions = repetitions;
        this.invertCards = invertCards;
        this.achievementTracker = new AchievementTracker();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Starts and runs the flashcard study session.
     */
    public void start() {
        System.out.println("=== Flashcard Study Session ===");
        System.out.println("Cards loaded: " + allCards.size());
        System.out.println("Required correct answers per card: " + repetitions);
        System.out.println("Card order: " + organizer.getClass().getSimpleName());
        if (invertCards) {
            System.out.println("Cards are inverted (answer → question mode).");
        }
        System.out.println("Type your answer and press Enter. Type 'quit' to exit.\n");

        // Track which cards still need more correct answers
        List<FlashCard> remaining = new ArrayList<>(allCards);

        int roundNumber = 1;

        while (!remaining.isEmpty()) {
            System.out.println("--- Round " + roundNumber + " ---");
            List<FlashCard> roundCards = organizer.organize(remaining);

            // Reset last-round wrong flags for this round
            for (FlashCard card : allCards) {
                card.setWrongInLastRound(false);
            }

            List<FlashCard> stillNeedPractice = new ArrayList<>();

            for (FlashCard card : roundCards) {
                boolean correct = askCard(card);

                if (correct) {
                    achievementTracker.checkConfident(card);
                    achievementTracker.checkRepeat(card);

                    // Only keep in remaining if needs more correct answers
                    if (card.getConsecutiveCorrect() < repetitions) {
                        stillNeedPractice.add(card);
                    }
                } else {
                    card.setWrongInLastRound(true);
                    achievementTracker.checkRepeat(card);
                    stillNeedPractice.add(card);
                }
            }

            achievementTracker.checkCorrect(roundCards);
            remaining = stillNeedPractice;
            roundNumber++;

            if (!remaining.isEmpty()) {
                System.out.println("\n" + remaining.size() + " card(s) still need practice.\n");
            }
        }

        System.out.println("\n=== Session Complete! ===");
        System.out.println("You have mastered all cards!");
        printSummary();
    }

    private boolean askCard(FlashCard card) {
        String displayQuestion = invertCards ? card.getAnswer() : card.getQuestion();
        String correctAnswer = invertCards ? card.getQuestion() : card.getAnswer();

        System.out.println("\nQ: " + displayQuestion);
        System.out.print("Your answer: ");

        long startTime = System.currentTimeMillis();
        String userAnswer = scanner.nextLine().trim();
        long elapsedMillis = System.currentTimeMillis() - startTime;
        double elapsedSeconds = elapsedMillis / 1000.0;

        if (userAnswer.equalsIgnoreCase("quit")) {
            System.out.println("Session ended by user.");
            printSummary();
            System.exit(0);
        }

        boolean correct = userAnswer.equalsIgnoreCase(correctAnswer);

        if (correct) {
            card.recordCorrect();
            System.out.println("✓ Correct! (" + String.format("%.1f", elapsedSeconds) + "s)");
            achievementTracker.checkSpeed(elapsedSeconds);
        } else {
            card.recordIncorrect();
            System.out.println("✗ Incorrect. The correct answer was: " + correctAnswer);
        }

        return correct;
    }

    private void printSummary() {
        System.out.println("\n--- Summary ---");
        for (FlashCard card : allCards) {
            String question = invertCards ? card.getAnswer() : card.getQuestion();
            int correct = card.getCorrectAttempts();
            int total = card.getTotalAttempts();
            double pct = total > 0 ? (correct * 100.0 / total) : 0;
            System.out.printf("  %-40s %d/%d (%.0f%%)%n", question, correct, total, pct);
        }

        List<String> achievements = achievementTracker.getEarnedAchievements();
        if (!achievements.isEmpty()) {
            System.out.println("\n--- Achievements Earned ---");
            for (String a : achievements) {
                System.out.println("  🏆 " + a);
            }
        }
    }
}
