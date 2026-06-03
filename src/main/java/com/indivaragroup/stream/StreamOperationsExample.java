package com.indivaragroup.stream;

import java.util.List;
import java.util.stream.Collectors;

public class StreamOperationsExample {
    public static void main(String[] args) {

        List<String> names = List.of("Budi", "Ani", "Citra", "Dodi", "Eva", "Bima");

        List result = names.stream()
                .filter(name -> name.length() > 3) // Intermediate: filter nama > 3 huruf
                .map(String::toUpperCase) // Intermediate: ubah ke huruf besar
                .sorted() // Intermediate: urutkan A-Z
                .collect(Collectors.toList()); // Terminal: kumpulkan ke List

        System.out.println(result);
    // Output: [BIMA, BUDI, CITRA, DODI]

    }
}
