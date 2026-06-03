package com.indivaragroup.retrieving;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RetrievingExample {
    public static void main(String[] args) {
        // limit: ambil 3 elemen pertama
        List first3 = Stream.of(10, 20, 30, 40, 50)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(first3); // [10, 20, 30]

        // skip: lewati 2 elemen pertama
        List after2 = Stream.of(10, 20, 30, 40, 50)
                .skip(2)
                .collect(Collectors.toList());
        System.out.println(after2); // [30, 40, 50]

        // Kombinasi skip + limit untuk pagination
        // Halaman 3, ukuran halaman 2
        int page = 3;
        int pageSize = 2;
        List pageData = Stream.iterate(1, n -> n + 1)
                .skip((long)(page - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        System.out.println("Halaman 3: " + pageData); // [5, 6]
    }
}
