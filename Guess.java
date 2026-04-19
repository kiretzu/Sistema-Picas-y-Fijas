public class Guess {

    private String value;

    public Guess(String value) {
        if (!isValid(value)) {
            throw new IllegalArgumentException("Invalid guess");
        }
        this.value = value;
    }

    private boolean isValid(String value) {
        if (value.length() != 4) return false;

        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) return false;
            for (int j = i + 1; j < value.length(); j++) {
                if (value.charAt(i) == value.charAt(j)) return false;
            }
        }
        return true;
    }

    public String getValue() {
        return value;
    }
}