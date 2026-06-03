package com.indivaragroup.foreach;

import java.util.List;
import java.util.stream.Collectors;

public class ForEachExample {
    public static void main(String[] args) {
        List<String> names = List.of("Budi", "Ani", "Citra", "Dodi");

        // forEach: terminal operation — cetak setiap nama
        System.out.println("=== forEach ===");
        names.stream()
                .forEach(System.out::println);
        // Output: Budi, Ani, Citra, Dodi
        // peek: intermediate operation — debug di tengah pipeline

        System.out.println("=== peek untuk debug ===");
        List result = names.stream()
                .peek(name -> System.out.println("Sebelum filter: " + name))
                .filter(name -> name.length() > 3)
                .peek(name -> System.out.println("Setelah filter: " + name))
                .collect(Collectors.toList());
        System.out.println("Hasil: " + result);
        // Output menunjukkan alur data melalui pipeline
    }
}
