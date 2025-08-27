package com.rokkhan.memorygame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardFactory {
    public static List<String> generateImagePairs(List<String> imageNames) {
        List<String> pairs = new ArrayList<>();

        for (String name : imageNames) {
            pairs.add(name);
            pairs.add(name);
        }
        Collections.shuffle(pairs);
        return pairs;
    }

    //public static List<Integer> generateNumberPairs(int totalCards) {
    //    List<Integer> values = new ArrayList<>();
    //    for (int i = 1; i <= totalCards / 2; i++) {
    //        values.add(i);
    //        values.add(i);
    //    }
    //    Collections.shuffle(values);
    //    return values;
    //}
}
