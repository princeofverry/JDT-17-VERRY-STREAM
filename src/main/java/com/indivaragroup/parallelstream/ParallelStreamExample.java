package com.indivaragroup.parallelstream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ParallelStreamExample {
    public static void main(String[] args) {
        // Cara 1: parallelStream() dari Collection
        List<Integer> numbers = IntStream.rangeClosed(1, 10)
                .boxed()
                .collect(Collectors.toList());
        List result = numbers.parallelStream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Genap: " + result); // [2, 4, 6, 8, 10]

        // Cara 2: parallel() dari Stream biasa
        List result2 = numbers.stream()
                .parallel()
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println("Dikali 2: " + result2);

        // Perbandingan waktu eksekusi
        long start = System.currentTimeMillis();
        long sumSequential = IntStream.rangeClosed(1, 1_000_000).sum();
        System.out.println("Sequential: " + (System.currentTimeMillis() - start) + "ms");
        start = System.currentTimeMillis();
        long sumParallel = IntStream.rangeClosed(1, 1_000_000).parallel().sum();
        System.out.println("Parallel: " + (System.currentTimeMillis() - start) + "ms");
    }
}
