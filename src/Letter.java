public class Letter {
    private final char value;

    public Letter(char value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Letter letter)) return false;
        return value == letter.value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}