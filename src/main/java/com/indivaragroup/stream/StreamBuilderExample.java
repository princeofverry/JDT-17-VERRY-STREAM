package com.indivaragroup.stream;

import java.util.stream.Stream;

public class StreamBuilderExample {
    public static void main(String[] args) {

        // making stream builder
        Stream.Builder<String> builder = Stream.builder();

        // menambahkan elemen 1 per 1
        builder.accept("Java");
        builder.accept("Stream");
        builder.accept("Builder");

        boolean addExtra = true;
        if (addExtra) {
            builder.accept("Extra Element");
        }

        // membangun stream dari builder
        Stream<String> stream = builder.build();
        stream.forEach(System.out::println);

    }
}
