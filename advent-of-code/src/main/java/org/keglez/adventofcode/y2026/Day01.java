package org.keglez.adventofcode.y2026;

import org.keglez.adventofcode.utils.AdventChallenge;

import java.io.IOException;
import java.util.*;


public class Day01 extends AdventChallenge {

    protected Day01(String path) throws IOException {
        super(path);
    }

    @Override
    public void solve() {
        System.out.println(data);

        // 1. Find total occurrences of each id.
        HashMap<Integer, Integer> occurrences = new HashMap<>();

        for (String key : data) {
            occurrences.merge(Integer.valueOf(key), 1, Integer::sum);
        }

        System.out.println(occurrences);

        // 2. Find top 3 modes.
        int first = 0;
        int second = 0;
        int third = 0;

        for (Integer key : occurrences.keySet()) {

            Integer value = occurrences.get(key);

            if (value >= occurrences.getOrDefault(first, 0)) {
                third = second;
                second = first;
                first = key;
                continue;
            }
            if (value >= occurrences.getOrDefault(second, 0)) {
                third = second;
                second = key;
                continue;
            }
            if (value >= occurrences.getOrDefault(third, 0)) {
                third = key;
            }
        }

        // 3. Multiply the 3 most common ids.
        int answer = first * second * third;
        System.out.println(answer);
    }

    static void main() throws IOException {
        Day01 challenge = new Day01("y2026/day01.csv");
        challenge.solve();
    }
}