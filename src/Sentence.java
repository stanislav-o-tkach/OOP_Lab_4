import java.util.Arrays;

public class Sentence {
    private final Word[] words;
    private final char punctuation;

    public Sentence(String sentence) {
        sentence = sentence.trim();

        punctuation = sentence.charAt(sentence.length() - 1);
        String content = sentence.substring(0, sentence.length() - 1);

        String[] split = content.split("\\s+");

        words = new Word[split.length];
        for (int i = 0; i < split.length; i++) {
            words[i] = new Word(split[i]);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sentence that)) return false;
        return punctuation == that.punctuation &&
                Arrays.equals(words, that.words);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Word w : words) {
            sb.append(w).append(" ");
        }
        sb.setLength(sb.length() - 1);
        sb.append(punctuation);
        return sb.toString();
    }
}
