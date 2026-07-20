package ph.edu.dlsu.lbycpob.hangman.render;

import java.io.IOException;

/**
 * Draws the hangman picture.
 *
 * UNDERSTAND: This interface separates drawing from game rules.
 * DECISION: The renderer can be changed later without rewriting Hangman.
 */
public interface HangmanRenderer {

    void render(int guessesRemaining) throws IOException;
}