package com.indivaragroup.primitivestream;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class PrimitiveStreamExample {
    public static void main(String[] args) {
        // IntStream.range: 1 sampai 4 (5 tidak termasuk)
        IntStream.range(1, 5)
                .forEach(System.out::println); // 1, 2, 3, 4
        // IntStream.rangeClosed: 1 sampai 5 (5 termasuk)
        IntStream.rangeClosed(1, 5)
                .forEach(System.out::println); // 1, 2, 3, 4, 5
        // IntStream.of: dari nilai langsung
        IntStream.of(10, 20, 30, 40)
                .forEach(System.out::println);
        // Konversi dari Stream ke IntStream
        java.util.List<Integer> list = java.util.List.of(1, 2, 3, 4, 5);
        IntStream intStream = list.stream()
                .mapToInt(Integer::intValue);
        System.out.println("Sum: " + intStream.sum()); // 15
        // DoubleStream
        DoubleStream.of(1.5, 2.5, 3.5)
                .forEach(System.out::println);
    }
}
