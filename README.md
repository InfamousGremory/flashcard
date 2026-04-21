# Flashcard System — CSA311 Homework 1

A command-line flashcard study system implemented in Java with Maven.

## Requirements
- Java 11+
- Maven 3.6+

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/flashcard-1.0-SNAPSHOT-jar-with-dependencies.jar <cards-file> [options]
```

Or use the wrapper script (after building):

```bash
# Example: random order, 2 repetitions required
java -jar target/flashcard-1.0-SNAPSHOT-jar-with-dependencies.jar sample-cards.txt --repetitions 2

# Worst-first ordering
java -jar target/flashcard-1.0-SNAPSHOT-jar-with-dependencies.jar sample-cards.txt --order worst-first

# Recent mistakes first, inverted cards
java -jar target/flashcard-1.0-SNAPSHOT-jar-with-dependencies.jar sample-cards.txt --order recent-mistakes-first --invertCards

# Show help
java -jar target/flashcard-1.0-SNAPSHOT-jar-with-dependencies.jar sample-cards.txt --help
```

## Options

| Option | Description | Default |
|--------|-------------|---------|
| `--help` | Display help and exit | — |
| `--order <order>` | Card ordering: `random`, `worst-first`, `recent-mistakes-first` | `random` |
| `--repetitions <num>` | Correct answers required per card | `1` |
| `--invertCards` | Swap question and answer | `false` |

## Cards File Format

Plain text file. Each card = two non-blank lines (question, then answer). Cards separated by optional blank lines. Lines starting with `#` are ignored.

```
What is the capital of France?
Paris

What is 2 + 2?
4
```

## Achievements

| Achievement | Condition |
|-------------|-----------|
| 🏆 SPEED | Answered a card in under 5 seconds |
| 🏆 CORRECT | All cards answered correctly in a round |
| 🏆 REPEAT | Answered a single card more than 5 times |
| 🏆 CONFIDENT | Answered a single card correctly at least 3 times |

## Card Organizers

- **Random** — shuffles cards each round
- **WorstFirst** — cards with lowest accuracy appear first
- **RecentMistakesFirst** — cards wrong in the previous round appear first; relative order within groups is preserved

## Tests

```bash
mvn test
```

## Maven Site

```bash
mvn site
# Open target/site/index.html
```

## CI

GitHub Actions runs on every push/PR:
- Builds the project
- Runs all tests
- Generates Maven site
