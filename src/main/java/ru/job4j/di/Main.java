package ru.job4j.di;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static String longestUniqueSubstring(String str) {
        String result = "";
        Set<String> set = new HashSet<>();
        Integer index = 0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                String c = str.substring(j, j + 1);
                set.add(c);
                index++;
                if (index != set.size()) {
                    if (result.length() < set.stream()
                            .collect(Collectors.joining("")).length()) {
                        result = set.stream()
                                .collect(Collectors.joining(""));
                    }
                    set.clear();
                    index = 0;
                    break;
                }
            }
        }
        return result;
    }
}