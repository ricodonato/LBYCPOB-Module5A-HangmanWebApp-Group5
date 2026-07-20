package ph.edu.dlsu.lbycpob.hangman.render;

import ph.edu.dlsu.lbycpob.hangman.utils.ClasspathResources;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

/**
 * Displays hangman ASCII art from resource text files.
 *
 * UNDERSTAND: display8.txt means 8 guesses remaining, while display0.txt means no guesses left.
 * DECISION: Art files are stored separately so drawings can change without editing code.
 */
public final class AsciiArtRenderer implements HangmanRenderer {

    private static final int MIN_GUESSES_REMAINING = 0;
    private static final int MAX_GUESSES_REMAINING = 8;

    private final String resourceBasePath;

    public AsciiArtRenderer(String resourceBasePath) {
        Objects.requireNonNull(resourceBasePath, "resourceBasePath must not be null");

        if (resourceBasePath.trim().isEmpty()) {
            throw new IllegalArgumentException("resourceBasePath must not be blank");
        }

        if (resourceBasePath.endsWith("/")) {
            this.resourceBasePath = resourceBasePath.substring(0, resourceBasePath.length() - 1);
        } else {
            this.resourceBasePath = resourceBasePath;
        }
    }

    @Override
    public void render(int guessesRemaining) throws IOException {
        if (guessesRemaining < MIN_GUESSES_REMAINING || guessesRemaining > MAX_GUESSES_REMAINING) {
            throw new IllegalArgumentException("guessesRemaining must be between 0 and 8");
        }

        String resourcePath = resourceBasePath + "/display" + guessesRemaining + ".txt";
        List<String> lines = ClasspathResources.readLines(resourcePath);

        for (String line : lines) {
            System.out.println(line);
        }
    }
}