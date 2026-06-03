package com.indivaragroup.collectors;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectorsExample {
    public static void main(String[] args) {
        List<String> names = List.of("Budi", "Ani", "Citra", "Budi", "Dodi");
        // toList: kumpulkan ke List (bisa duplikat)
        List nameList = names.stream()
                .collect(Collectors.toList());
        System.out.println("List: " + nameList); // [Budi, Ani, Citra, Budi, Dodi]
        // toSet: kumpulkan ke Set (hapus duplikat)
        Set nameSet = names.stream()
                .collect(Collectors.toSet());
        System.out.println("Set: " + nameSet); // [Budi, Ani, Citra, Dodi] (tanpa duplikat)
        // joining: gabungkan String
        String joined = names.stream()
                .distinct()
                .collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined); // Budi, Ani, Citra, Dodi
        // joining dengan prefix dan suffix
        String formatted = names.stream()
                .distinct()
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("Formatted: " + formatted); // [Budi, Ani, Citra, Dodi]
    }
}
