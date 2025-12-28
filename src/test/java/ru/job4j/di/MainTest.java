package ru.job4j.di;

import org.junit.Test;
import static org.assertj.core.api.Assertions.*;

public class MainTest {
    @Test
    public void whenStringIsEmpty() {
        String str = "";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("");
    }

    @Test
    public void whenStringHasUniqueCharacters() {
        String str = "abcde";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("abcde");
    }

    @Test
    public void whenStringHasRepeatedCharacters() {
        String str = "abcbcde";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("bcde");
    }

    @Test
    public void whenStringHasAllRepeatedCharacters() {
        String str = "aaaaa";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("a");
    }

    @Test
    public void whenStringHasUniqueCharactersAfterFirst() {
        String str = "dvdf";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("vdf");
    }

    @Test
    public void whenStringHasRepeatedCharactersThenCAB() {
        String str = "abcabcbb";
        assertThat(Main.longestUniqueSubstring(str)).isEqualTo("abc");
    }
}