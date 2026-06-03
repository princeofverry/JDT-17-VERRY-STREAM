package com.indivaragroup.partitioningby;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitioningByExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // partitioningBy: pisahkan genap dan ganjil
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Genap (true): " + partitioned.get(true));
        // Genap (true): [2, 4, 6, 8, 10]
        System.out.println("Ganjil (false): " + partitioned.get(false));
        // Ganjil (false): [1, 3, 5, 7, 9]
        // partitioningBy + downstream: hitung jumlah per partisi
        Map countPartitioned = numbers.stream()
                .collect(Collectors.partitioningBy(
                        n -> n % 2 == 0,
                        Collectors.counting()
                ));
        System.out.println("Jumlah genap: " + countPartitioned.get(true)); // 5
        System.out.println("Jumlah ganjil: " + countPartitioned.get(false)); // 5

    }
}
