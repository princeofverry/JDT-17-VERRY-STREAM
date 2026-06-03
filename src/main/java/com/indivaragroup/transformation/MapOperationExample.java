package com.indivaragroup.transformation;

import java.util.List;
import java.util.stream.Collectors;

public class MapOperationExample {
    public static void main(String[] args) {
        List<String> names = List.of("budi", "ani", "citra", "dodi");
        // map: String -> String (ubah ke huruf kapital)

        List upperNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(upperNames); // [BUDI, ANI, CITRA, DODI]

        // map: String -> Integer (ubah ke panjang string)
        List nameLengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println(nameLengths); // [4, 3, 5, 4]

        // map: String -> String (tambah prefix)
        List greetings = names.stream()
                .map(name -> "Halo, " + name + "!")
                .collect(Collectors.toList());
        System.out.println(greetings); // [Halo, budi!, Halo, ani!, ...]
    }
}
