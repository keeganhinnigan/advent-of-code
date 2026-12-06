package org.keglez.adventofcode.y2026;

import org.keglez.adventofcode.utils.AdventChallenge;

import java.io.IOException;
import java.util.HashMap;


public class Day02 extends AdventChallenge {

    protected Day02(String path) throws IOException {
        super(path);
    }

    @Override
    public void solve() {

        String checkpoints = data.getFirst();
        int answer = 0;

        HashMap<Character, Integer> pattern = new HashMap<>();
        pattern.put('r', 1);
        pattern.put('o', 2);
        pattern.put('y', 3);
        pattern.put('g', 4);
        pattern.put('b', 5);
        pattern.put('v', 6);


        for (int i = 0; i < checkpoints.length(); i++) {

            // Catch out-bounds.
            if (i == checkpoints.length()-1) break;

            // Get characters.
            int start = pattern.get(checkpoints.charAt(i));
            int end = pattern.get(checkpoints.charAt(i + 1));

            int step = 0;

            if (start > end) step = (end - start) + 6;
            else step = (start - end) * -1;

            if (step == 0) step = 6;

            answer += step;
        }

        System.out.println(answer);
    }

    static void main() throws IOException {
        Day02 challenge = new Day02("y2026/day02.csv");
        challenge.solve();
    }
}