package com.indivaragroup.reduce;

import java.util.List;
import java.util.Optional;

public class ReduceExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);

        // reduce tanpa identity: mengembalikan Optional
        Optional sum = numbers.stream()
                .reduce((a, b) -> a + b);
        System.out.println("Sum: " + sum.get()); // 15

        // reduce dengan identity (nilai awal): mengembalikan langsung nilai
        int sumWithIdentity = numbers.stream()
                .reduce(0, (a, b) -> a + b); // 0 adalah identity untuk penjumlahan
        System.out.println("Sum: " + sumWithIdentity); // 15

        // reduce untuk perkalian (identity = 1)
        int product = numbers.stream()
                .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product); // 120 (1*2*3*4*5)

        // reduce untuk mencari string terpanjang
        List<String> words = List.of("Java", "Stream", "API", "Reduce");
        Optional longest = words.stream()
                .reduce((a, b) -> a.length() >= b.length() ? a : b);
        System.out.println("Terpanjang: " + longest.get()); // Stream
    }
}
