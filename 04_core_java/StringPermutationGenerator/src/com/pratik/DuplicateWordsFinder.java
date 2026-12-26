package com.pratik;


import java.util.*;

public class DuplicateWordsFinder {
    public static void main(String[] args) {
        String sentence = "java is easy and java is powerful";

        Map<String, Integer> map = new LinkedHashMap<>();

        for (String word : sentence.split("\\s+")) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        map.forEach((word, count) -> {
            if (count > 1) {
                System.out.println(word + " : " + count);
            }
        });
    }
}

