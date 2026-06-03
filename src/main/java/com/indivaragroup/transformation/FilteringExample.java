package com.indivaragroup.transformation;

import java.util.List;
import java.util.stream.Collectors;

public class FilteringExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 2, 3, 4, 4, 5, 6, 7, 8, 9, 10);

        // filter: hanya angka genap
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Genap: " + evens); // [2, 2, 4, 4, 6, 8, 10]

        // distinct: hapus duplikat
        List<Integer> unique = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Unik: " + unique); // [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

        // limit + skip: pagination (halaman 2, 3 item per halaman)
        List<Integer> page2 = numbers.stream()
                .distinct()
                .skip(3) // lewati 3 item pertama (halaman 1)
                .limit(3) // ambil 3 item berikutnya (halaman 2)
                .collect(Collectors.toList());
        System.out.println("Halaman 2: " + page2); // [4, 5, 6]


    }
}
