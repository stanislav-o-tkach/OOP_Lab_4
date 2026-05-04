import java.util.Arrays;

public class Text {
    private final Sentence[] sentences;

    public Text(String text) {
        text = text.replaceAll("\\s+", " ");

        String[] split = text.split("(?<=[.!?])");

        sentences = new Sentence[split.length];
        for (int i = 0; i < split.length; i++) {
            sentences[i] = new Sentence(split[i].trim());
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Text text)) return false;
        return Arrays.equals(sentences, text.sentences);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s).append(" ");
        }
        return sb.toString().trim();
    }
}
