package com.epam.autotasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.IntStream;

public class CatGenerator {

    public static List<Cat> generateCats(int count) {
        String[] catNames = { "NINA", "BOMBON", "MORA", "CANELA", "TOM", "MIMI" };
        Random rand = new Random();
        Cat.Breed[] breeds = Cat.Breed.values();

        List<Cat> generatedCats = Stream
                .generate(() -> new Cat(catNames[rand.nextInt(6)], rand.nextInt(20), breeds[rand.nextInt(5)]))
                .limit(count)
                .collect(Collectors.toList());
        return generatedCats;
    }

    public static long generateFood(int familySize, int skip) {
        if (familySize < 0 || skip < 0)
            throw new IllegalArgumentException("Input arguments cannot be negative");
        if (skip > familySize)
            return 0;

        return IntStream.range(0, familySize)
                .skip(skip)
                .mapToLong(i -> 4L << i)  
                .reduce(0L, (sum, value) -> {
                    if (sum > Long.MAX_VALUE - value) {
                        throw new ArithmeticException();
                    }
                    return sum + value;
                });

        

    }
}
