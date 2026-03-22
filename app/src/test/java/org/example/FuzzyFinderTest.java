package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class FuzzyFinderTest {
    // Test if linear search can find gold in a sorted list
    @Test
    public void testLinearSearchSorted() {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();
        ArrayList<Fuzzy> sorted = generator.sortedRainbowFuzzies();
        int index = finder.linearSearch(sorted);
        assertTrue(index >= 0, "Linear search should find gold in sorted list");
        assertEquals("gold", sorted.get(index).color);
    }

    // Test if binary search can find gold in a sorted list
    @Test
    public void testBinarySearchSorted() {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();
        ArrayList<Fuzzy> sorted = generator.sortedRainbowFuzzies();
        int index = finder.binarySearch(sorted);
        assertTrue(index >= 0, "Binary search should find gold in sorted list");
        assertEquals("gold", sorted.get(index).color);
    }

    // Test if linear search can find gold in a random list
    @Test
    public void testLinearSearchRandom() {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();
        ArrayList<Fuzzy> random = generator.randomizedRainbowFuzzies();
        int index = finder.linearSearch(random);
        assertTrue(index >= 0, "Linear search should find gold in random list");
        assertEquals("gold", random.get(index).color);
    }

    // Test if binary search can find gold in a random list
    @Test
    public void testBinarySearchRandom() {
        FuzzyListGenerator generator = new FuzzyListGenerator();
        FuzzyFinder finder = new FuzzyFinder();
        ArrayList<Fuzzy> random = generator.randomizedRainbowFuzzies();
        int index = finder.binarySearch(random);
        // Binary search is not guaranteed to find gold in a random list
        // so we assert that it either fails to find gold (-1), OR if it 
        // finds an index, that index is not gold
        if (index == -1) {
            assertEquals(-1, index);
        } 
        else {
            assertNotEquals("gold", random.get(index).color,
                "Binary search should not reliably find gold in a random list");
        }
    }
}