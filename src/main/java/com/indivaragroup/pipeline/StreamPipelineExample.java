package com.indivaragroup.pipeline;

import java.util.List;
import java.util.stream.Collectors;

public class StreamPipelineExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 7, 4, 6, 10);

        // Pipeline lengkap:
        // 1. Source: numbers.stream()
        // 2. Intermediate: filter angka genap
        // 3. Intermediate: kalikan 2
        // 4. Intermediate: urutkan ascending
        // 5. Terminal: collect ke List

        List result = numbers.stream()
                .filter(n -> n % 2 == 0) // [8, 2, 4, 6, 10]
                .map(n -> n * 2)       // [16, 4, 8, 12, 20]
                .sorted()                   // [4, 8, 12, 16, 20]
                .collect(Collectors.toList()); // terminal

        System.out.println(result);
    }
}
