package com.indivaragroup.transformation;

import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {
    public static void main(String[] args) {
        // Kasus: List of List (nested collection)
        List<List<String>> nestedList = List.of(
                List.of("Java", "Kotlin"),
                List.of("Python", "Ruby"),
                List.of("Go", "Rust")
        );

        // Tanpa flatMap: Stream<List<String>> — masih nested
        // Dengan flatMap: Stream<String> — sudah diratakan
        List<String> flatList = nestedList.stream()
                .flatMap(list -> list.stream()) // atau: .flatMap(Collection::stream)
                .collect(Collectors.toList());
        System.out.println(flatList);
        // Output: [Java, Kotlin, Python, Ruby, Go, Rust]

        // Contoh lain: memecah kalimat menjadi kata-kata
        List<String> sentences = List.of("Hello World", "Java Stream");
        List<String> words = sentences.stream()
                .flatMap(sentence -> java.util.Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());
        System.out.println(words); // [Hello, World, Java, Stream]


    }
}
