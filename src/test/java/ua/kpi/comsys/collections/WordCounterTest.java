package ua.kpi.comsys.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WordCounterTest {

    private WordCounter wordCounter;

    @BeforeEach
    void setUp() {
        wordCounter = new WordCounter();
    }

    @Test
    @DisplayName("countWords throws IllegalArgumentException for null list")
    void countWordsThrowsForNullList() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> wordCounter.countWords(null));
        assertEquals("textLines cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("getUniqueWords throws IllegalArgumentException for null list")
    void getUniqueWordsThrowsForNullList() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> wordCounter.getUniqueWords(null));
        assertEquals("textLines cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("countWords returns empty map for empty list")
    void countWordsReturnsEmptyMapForEmptyList() {
        assertTrue(wordCounter.countWords(Collections.emptyList()).isEmpty());
    }

    @Test
    @DisplayName("getUniqueWords returns empty set for empty list")
    void getUniqueWordsReturnsEmptySetForEmptyList() {
        assertTrue(wordCounter.getUniqueWords(Collections.emptyList()).isEmpty());
    }

    @Test
    @DisplayName("countWords returns empty map for empty and blank lines")
    void countWordsReturnsEmptyMapForBlankLines() {
        List<String> lines = List.of("", "   ", "  ,.!?;:-  ");
        assertTrue(wordCounter.countWords(lines).isEmpty());
    }

    @Test
    @DisplayName("getUniqueWords returns empty set for empty and blank lines")
    void getUniqueWordsReturnsEmptySetForBlankLines() {
        List<String> lines = List.of("", "   ", "  ,.!?;:-  ");
        assertTrue(wordCounter.getUniqueWords(lines).isEmpty());
    }

    @Test
    @DisplayName("countWords skips null elements of the list")
    void countWordsSkipsNullElements() {
        List<String> lines = Arrays.asList("hello", null, "hello world");
        assertEquals(Map.of("hello", 2, "world", 1), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("getUniqueWords skips null elements of the list")
    void getUniqueWordsSkipsNullElements() {
        List<String> lines = new ArrayList<>();
        lines.add(null);
        lines.add("hello");
        assertEquals(Set.of("hello"), wordCounter.getUniqueWords(lines));
    }

    @Test
    @DisplayName("countWords ignores letter case")
    void countWordsIgnoresCase() {
        List<String> lines = List.of("Java JAVA java");
        assertEquals(Map.of("java", 3), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("getUniqueWords returns lower-cased words")
    void getUniqueWordsReturnsLowerCasedWords() {
        List<String> lines = List.of("Java JAVA java");
        assertEquals(Set.of("java"), wordCounter.getUniqueWords(lines));
    }

    @Test
    @DisplayName("countWords treats punctuation and repeated spaces as separators")
    void countWordsHandlesPunctuationAndSpaces() {
        List<String> lines = List.of("hello,  world!!");
        assertEquals(Map.of("hello", 1, "world", 1), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords treats a sequence of digits as a word")
    void countWordsKeepsNumbers() {
        List<String> lines = List.of("2025 2025");
        assertEquals(Map.of("2025", 2), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords keeps mixed letters and digits as one word")
    void countWordsKeepsMixedAlphanumericWords() {
        List<String> lines = List.of("abc123 abc123");
        assertEquals(Map.of("abc123", 2), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords excludes Cyrillic words")
    void countWordsExcludesCyrillicWords() {
        List<String> lines = List.of("привіт java світ");
        assertEquals(Map.of("java", 1), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords treats non-Latin letters as separators")
    void countWordsTreatsNonLatinLettersAsSeparators() {
        List<String> lines = List.of("café");
        assertEquals(Map.of("caf", 1), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords treats underscore as a separator")
    void countWordsTreatsUnderscoreAsSeparator() {
        List<String> lines = List.of("snake_case");
        assertEquals(Map.of("snake", 1, "case", 1), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("countWords sums occurrences across multiple lines")
    void countWordsSumsAcrossLines() {
        List<String> lines = List.of("one two", "two three", "three three");
        assertEquals(Map.of("one", 1, "two", 2, "three", 3), wordCounter.countWords(lines));
    }

    @Test
    @DisplayName("getUniqueWords contains no duplicates")
    void getUniqueWordsHasNoDuplicates() {
        List<String> lines = List.of("a b a", "B c", "c A");
        assertEquals(Set.of("a", "b", "c"), wordCounter.getUniqueWords(lines));
    }
}
