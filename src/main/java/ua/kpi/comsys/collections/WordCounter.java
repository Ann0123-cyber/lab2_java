package ua.kpi.comsys.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Frequency analyzer for words in text lines.
 * A word is a sequence of Latin letters and digits; all words are lower-cased.
 */
public class WordCounter {

    private static final Pattern WORD_PATTERN = Pattern.compile("[A-Za-z0-9]+");
    private static final String NULL_LINES_MESSAGE = "textLines cannot be null";

    /**
     * Counts occurrences of each word across all given lines.
     *
     * @param textLines lines of text; {@code null} elements are skipped
     * @return map from lower-cased word to its number of occurrences
     * @throws IllegalArgumentException if {@code textLines} is {@code null}
     */
    public Map<String, Integer> countWords(List<String> textLines) {
        validate(textLines);
        Map<String, Integer> counts = new HashMap<>();
        for (String word : extractWords(textLines)) {
            counts.merge(word, 1, Integer::sum);
        }
        return counts;
    }

    /**
     * Returns all distinct words found in the given lines.
     *
     * @param textLines lines of text; {@code null} elements are skipped
     * @return set of distinct lower-cased words
     * @throws IllegalArgumentException if {@code textLines} is {@code null}
     */
    public Set<String> getUniqueWords(List<String> textLines) {
        validate(textLines);
        return new HashSet<>(extractWords(textLines));
    }

    private void validate(List<String> textLines) {
        if (textLines == null) {
            throw new IllegalArgumentException(NULL_LINES_MESSAGE);
        }
    }

    private List<String> extractWords(List<String> textLines) {
        List<String> words = new ArrayList<>();
        for (String line : textLines) {
            if (line == null) {
                continue;
            }
            Matcher matcher = WORD_PATTERN.matcher(line);
            while (matcher.find()) {
                words.add(matcher.group().toLowerCase(Locale.ROOT));
            }
        }
        return words;
    }
}
