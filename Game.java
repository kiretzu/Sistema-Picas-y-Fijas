import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {

    private String secretNumber;
    private List<Attempt> attempts;
    private String status;
    private int maxAttempts;

    public Game(int maxAttempts) {
        this.secretNumber = generateSecretNumber();
        this.attempts = new ArrayList<>();
        this.status = "IN_PROGRESS";
        this.maxAttempts = maxAttempts;
    }

    public Result makeAttempt(String guess) {
        if (!status.equals("IN_PROGRESS")) {
            throw new IllegalStateException("Game is not active");
        }

        Guess userGuess = new Guess(guess);
        Result result = evaluate(userGuess.getValue());

        Attempt attempt = new Attempt(userGuess.getValue(), result.getPicas(), result.getFijas());
        attempts.add(attempt);

        if (result.getFijas() == 4) {
            status = "WON";
        } else if (attempts.size() >= maxAttempts) {
            status = "LOST";
        }

        return result;
    }

    private Result evaluate(String guess) {
        int picas = 0;
        int fijas = 0;

        for (int i = 0; i < 4; i++) {
            if (guess.charAt(i) == secretNumber.charAt(i)) {
                fijas++;
            } else if (secretNumber.contains(String.valueOf(guess.charAt(i)))) {
                picas++;
            }
        }

        return new Result(picas, fijas);
    }

    private String generateSecretNumber() {
        Random random = new Random();
        String number = "";

        while (number.length() < 4) {
            int digit = random.nextInt(10);
            if (!number.contains(String.valueOf(digit))) {
                number += digit;
            }
        }

        return number;
    }

    public String getStatus() {
        return status;
    }

    public List<Attempt> getAttempts() {
        return attempts;
    }
}