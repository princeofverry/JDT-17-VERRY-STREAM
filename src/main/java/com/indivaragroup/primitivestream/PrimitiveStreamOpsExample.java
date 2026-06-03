package com.indivaragroup.primitivestream;

import java.util.IntSummaryStatistics;
import java.util.stream.IntStream;

public class PrimitiveStreamOpsExample {
    public static void main(String[] args) {
        // Operasi dasar pada IntStream
        IntStream numbers = IntStream.rangeClosed(1, 10); // 1 sampai 10
        // sum, average, min, max — tanpa Comparator!
        System.out.println("Sum: " + IntStream.rangeClosed(1, 10).sum()); // 55
        System.out.println("Avg: " + IntStream.rangeClosed(1, 10).average().getAsDouble()); // 5.5
        System.out.println("Min: " + IntStream.rangeClosed(1, 10).min().getAsInt()); // 1
        System.out.println("Max: " + IntStream.rangeClosed(1, 10).max().getAsInt()); // 10
        // summaryStatistics: dapatkan semua statistik sekaligus
        IntSummaryStatistics stats = IntStream.rangeClosed(1, 10)
                .summaryStatistics();
        System.out.println("Count: " + stats.getCount()); // 10
        System.out.println("Sum: " + stats.getSum()); // 55
        System.out.println("Min: " + stats.getMin()); // 1
        System.out.println("Max: " + stats.getMax()); // 10
        System.out.println("Avg: " + stats.getAverage()); // 5.5
        // boxed: konversi IntStream ke Stream<Integer>
        java.util.List<Integer> list = IntStream.rangeClosed(1, 5)
                .boxed()
                .collect(java.util.stream.Collectors.toList());
        System.out.println(list); // [1, 2, 3, 4, 5]
    }
}
