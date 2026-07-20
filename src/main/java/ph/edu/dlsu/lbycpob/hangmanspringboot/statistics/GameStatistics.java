package ph.edu.dlsu.lbycpob.hangmanspringboot.statistics;

// [UNDERSTAND]: tracks games played, games won, and best result across a session
// [DECISION]: fields private, only updatable via recordGame() - enforces correct win/best logic
public final class GameStatistics {

    private int gamesPlayed;
    private int gamesWon;
    private int best;

    // [UNDERSTAND]: increments gamesPlayed always; on a win, increments gamesWon and updates best
    // [DECISION]: nested if, not if-else - "is it a win" and "is it a new best" aren't mutually exclusive
    public void recordGame(int guessesRemaining) {
        gamesPlayed++;

        if (guessesRemaining > 0) {
            gamesWon++;
            if (guessesRemaining > best) {
                best = guessesRemaining;
            }
        }
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getGamesWon() {
        return gamesWon;
    }

    public int getBest() {
        return best;
    }
}
