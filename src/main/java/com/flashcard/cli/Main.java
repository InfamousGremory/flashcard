package com.flashcard.cli;

import com.flashcard.model.FlashCard;
import com.flashcard.organizer.CardOrganizer;
import com.flashcard.organizer.RandomSorter;
import com.flashcard.organizer.RecentMistakesFirstSorter;
import com.flashcard.organizer.WorstFirstSorter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

/**
 * Main entry point for the Flashcard CLI application.
 *
 * <p>Usage: flashcard {@code <cards-file>} [options]
 */
public class Main {

    private static final String ORDER_RANDOM = "random";
    private static final String ORDER_WORST_FIRST = "worst-first";
    private static final String ORDER_RECENT_MISTAKES = "recent-mistakes-first";
    private static final int DEFAULT_REPETITIONS = 1;

    /**
     * Application entry point.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Options options = buildOptions();
        CommandLineParser parser = new DefaultParser();
        HelpFormatter formatter = new HelpFormatter();

        // If --help is anywhere in args, print help and exit immediately
        for (String arg : args) {
            if (arg.equals("--help") || arg.equals("-h")) {
                printHelp(formatter, options);
                return;
            }
        }

        if (args.length < 1) {
            System.err.println("Error: No cards file specified.");
            printHelp(formatter, options);
            System.exit(1);
        }

        String cardsFile = args[0];

        // Build args without the file for parsing
        String[] optionArgs = new String[args.length - 1];
        System.arraycopy(args, 1, optionArgs, 0, args.length - 1);

        CommandLine cmd;
        try {
            cmd = parser.parse(options, optionArgs);
        } catch (ParseException e) {
            System.err.println("Error parsing options: " + e.getMessage());
            printHelp(formatter, options);
            System.exit(1);
            return;
        }

        // Parse --order
        String order = cmd.getOptionValue("order", ORDER_RANDOM);
        if (!order.equals(ORDER_RANDOM)
            && !order.equals(ORDER_WORST_FIRST)
            && !order.equals(ORDER_RECENT_MISTAKES)) {
            System.err.println("Error: Invalid order '" + order + "'. "
                + "Valid options: random, worst-first, recent-mistakes-first");
            System.exit(1);
            return;
        }

        // Parse --repetitions
        int repetitions = DEFAULT_REPETITIONS;
        if (cmd.hasOption("repetitions")) {
            try {
                repetitions = Integer.parseInt(cmd.getOptionValue("repetitions"));
                if (repetitions < 1) {
                    System.err.println("Error: --repetitions must be at least 1.");
                    System.exit(1);
                    return;
                }
            } catch (NumberFormatException e) {
                System.err.println("Error: --repetitions must be an integer.");
                System.exit(1);
                return;
            }
        }

        boolean invertCards = cmd.hasOption("invertCards");

        // Load cards
        CardFileReader reader = new CardFileReader();
        List<FlashCard> cards;
        try {
            cards = reader.readCards(cardsFile);
        } catch (IOException e) {
            System.err.println("Error reading cards file '" + cardsFile + "': " + e.getMessage());
            System.exit(1);
            return;
        }

        if (cards.isEmpty()) {
            System.err.println("Error: No cards found in file '" + cardsFile + "'.");
            System.exit(1);
            return;
        }

        // Select organizer
        CardOrganizer organizer;
        switch (order) {
            case ORDER_WORST_FIRST:
                organizer = new WorstFirstSorter();
                break;
            case ORDER_RECENT_MISTAKES:
                organizer = new RecentMistakesFirstSorter();
                break;
            default:
                organizer = new RandomSorter();
        }

        // Run session
        FlashCardSession session = new FlashCardSession(cards, organizer, repetitions, invertCards);
        session.start();
    }

    private static Options buildOptions() {
        Options options = new Options();

        options.addOption(Option.builder("h")
            .longOpt("help")
            .desc("Display help information")
            .build());

        options.addOption(Option.builder()
            .longOpt("order")
            .hasArg()
            .argName("order")
            .desc("Card ordering: random, worst-first, recent-mistakes-first (default: random)")
            .build());

        options.addOption(Option.builder()
            .longOpt("repetitions")
            .hasArg()
            .argName("num")
            .desc("Number of correct answers required per card (default: 1)")
            .build());

        options.addOption(Option.builder()
            .longOpt("invertCards")
            .desc("Swap question and answer on all cards (default: false)")
            .build());

        return options;
    }

    private static void printHelp(HelpFormatter formatter, Options options) {
        formatter.printHelp(
            "flashcard <cards-file> [options]",
            "\nA simple flashcard learning system.\n\nOptions:",
            options,
            "\nCards file format:\n"
                + "  Each card is two lines: first the question, then the answer.\n"
                + "  Cards are separated by blank lines.\n\n"
                + "Example:\n"
                + "  What is the capital of France?\n"
                + "  Paris\n\n"
                + "  What is 2 + 2?\n"
                + "  4\n"
        );
    }
}
