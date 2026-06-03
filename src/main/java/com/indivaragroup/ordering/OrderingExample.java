package com.indivaragroup.ordering;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class OrderingExample {
    public static void main(String[] args) {
        List<String> names = List.of("Citra", "Budi", "Eva", "Ani", "Dodi");
        // sorted(): urutan natural (A-Z)
        List ascending = names.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("A-Z: " + ascending); // [Ani, Budi, Citra, Dodi, Eva]
        // sorted(Comparator.reverseOrder()): urutan terbalik (Z-A)
        List descending = names.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Z-A: " + descending); // [Eva, Dodi, Citra, Budi, Ani]
        // sorted dengan custom Comparator: urutkan berdasarkan panjang nama
        List byLength = names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
        System.out.println("By length: " + byLength); // [Ani, Eva, Budi, Dodi, Citra]

    }
}
