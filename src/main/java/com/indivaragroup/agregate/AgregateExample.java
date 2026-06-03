package com.indivaragroup.agregate;

import java.util.List;
import java.util.Optional;

public class AgregateExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 7, 4, 6);
        // count: hitung jumlah elemen
        long count = numbers.stream().count();
        System.out.println("Jumlah: " + count); // 9
        // max: cari nilai terbesar
        Optional max = numbers.stream()
                .max(Integer::compareTo);
        System.out.println("Max: " + max.get()); // 9
        // min: cari nilai terkecil
        Optional min = numbers.stream()
                .min(Integer::compareTo);
        System.out.println("Min: " + min.get()); // 1
        // sum & average: konversi ke IntStream dulu
        int sum = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Sum: " + sum); // 45
        double avg = numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println("Average: " + avg); // 5.0
    }
}
