package com.indivaragroup.collectors;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsToMapExample {
    public static void main(String[] args) {
        List<String> names = List.of("Budi", "Ani", "Citra", "Dodi");

        // toMap: nama sebagai key, panjang nama sebagai value
        Map nameLengthMap = names.stream()
                .collect(Collectors.toMap(
                        name -> name, // key: nama itu sendiri
                        name -> name.length() // value: panjang nama
                ));
        System.out.println(nameLengthMap);
        // {Budi=4, Ani=3, Citra=5, Dodi=4}
        // toMap dengan method reference

        Map map2 = names.stream()
                .collect(Collectors.toMap(
                        name -> name,
                        String::length
                ));

        // toMap dengan merge function (untuk key duplikat)
        List<String> withDuplicate = List.of("Budi", "Ani", "Budi");
        Map mergedMap = withDuplicate.stream()
                .collect(Collectors.toMap(
                        name -> name,
                        name -> 1,
                        (existing, newVal) -> existing + newVal // gabungkan jika duplikat
                ));
        System.out.println(mergedMap); // {Budi=2, Ani=1}
    }
}
