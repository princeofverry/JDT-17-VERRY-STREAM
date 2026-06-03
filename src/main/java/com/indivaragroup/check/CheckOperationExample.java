package com.indivaragroup.check;

import java.util.List;

public class CheckOperationExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(2, 4, 6, 8, 10);

        // anyMatch: apakah ada angka yang lebih besar dari 5?
        boolean hasLarge = numbers.stream()
                .anyMatch(n -> n > 5);
        System.out.println("Ada yang > 5: " + hasLarge); // true

        // allMatch: apakah semua angka adalah genap?
        boolean allEven = numbers.stream()
                .allMatch(n -> n % 2 == 0);
        System.out.println("Semua genap: " + allEven); // true

        // noneMatch: apakah tidak ada angka negatif?
        boolean noNegative = numbers.stream()
                .noneMatch(n -> n < 0);
        System.out.println("Tidak ada negatif: " + noNegative); // true

        // Contoh dengan String
        List<String> names = List.of("Budi", "Ani", "Citra");

        boolean hasShortName = names.stream()
                .anyMatch(name -> name.length() <= 3);
        System.out.println("Ada nama <= 3 huruf: " + hasShortName); // true (Ani)
    }
}
