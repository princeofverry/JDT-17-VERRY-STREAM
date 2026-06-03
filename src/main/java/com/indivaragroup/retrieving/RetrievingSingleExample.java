package com.indivaragroup.retrieving;

import java.util.List;
import java.util.Optional;

public class RetrievingSingleExample {
    public static void main(String[] args) {
        List<String> names = List.of("Budi", "Ani", "Citra", "Dodi");
        // findFirst: ambil nama pertama yang diawali huruf 'C'
        Optional first = names.stream()
                .filter(name -> name.startsWith("C"))
                .findFirst();
        // Cara 1: cek dengan isPresent()
        if (first.isPresent()) {
            System.out.println("Ditemukan: " + first.get()); // Citra
        }
        // Cara 2: gunakan orElse() untuk nilai default
        String result = names.stream()
                .filter(name -> name.startsWith("Z"))
                .findFirst()
                .orElse("Tidak ditemukan");
        System.out.println(result); // Tidak ditemukan
        // Cara 3: gunakan ifPresent() untuk aksi langsung
        names.stream()
                .filter(name -> name.length() == 3)
                .findFirst()
                .ifPresent(name -> System.out.println("Nama 3 huruf: " + name)); // Ani

    }
}
