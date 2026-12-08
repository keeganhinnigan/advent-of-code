package org.keglez.adventofcode.y2026;

import org.keglez.adventofcode.utils.AdventChallenge;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Day03 extends AdventChallenge {

    protected Day03(String path) throws IOException {
        super(path);
    }

    public void task01() {

        // Get height and width of the forest.
        int height, width = data.getFirst().length()-1;


        // Convert 2d array to 1d array.
        StringBuilder groundData = new StringBuilder();
        for (String item : data) groundData.append(item);


        // Map the coords of each tree.
        HashMap<Integer, LinkedHashSet<Integer>> treeCoords = new HashMap<>();


        // Build coordinate map.
        int yCoordinates = 0;

        for (int xCoordinates = 0; yCoordinates < data.size() + 1; xCoordinates++) {

            int index = xCoordinates+(yCoordinates*width);
            System.out.println(index);

            if (groundData.charAt(index) == '#') {
                treeCoords.putIfAbsent(yCoordinates, new LinkedHashSet<>());
                treeCoords.get(yCoordinates).add(xCoordinates);
            }

            if (xCoordinates == width) {
                System.out.println(xCoordinates);
                xCoordinates = 0;
                yCoordinates += 1;
            }
        }

        System.out.println(treeCoords);
    }

    @Override
    public void solve()
    {
        this.task01();
    }

    static void main() throws IOException {
        Day03 day03 = new Day03("y2026/day03.csv");
        day03.solve();
    }
}
