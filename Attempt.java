import java.time.LocalDateTime;

public class Attempt {

    private String guess;
    private int picas;
    private int fijas;
    private LocalDateTime timestamp;

    public Attempt(String guess, int picas, int fijas) {
        this.guess = guess;
        this.picas = picas;
        this.fijas = fijas;
        this.timestamp = LocalDateTime.now();
    }

    public String getGuess() {
        return guess;
    }

    public int getPicas() {
        return picas;
    }

    public int getFijas() {
        return fijas;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}