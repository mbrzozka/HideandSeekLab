package org.example;

import java.util.ArrayList;

public class FuzzyFinder {
    // Logic for finding gold fuzzy using linear search
    public int linearSearch(ArrayList<Fuzzy> fuzzies) {
        // For each fuzzy in the list, check if it is gold
        for (int i = 0; i < fuzzies.size(); i++) {
            // If fuzzy is gold, return index
            if (fuzzies.get(i).color.equals("gold")) {
                return i;
            }
        }
        return -1;
    }
    // Logic for finding gold fuzzy using binary search
    public int binarySearch(ArrayList<Fuzzy> fuzzies) {
        int low = 0;
        int high = fuzzies.size() - 1;
        // While low is less than or equal to high, continue searching
        while (low <= high) {
            // Find the middle index and get the color of the fuzzy
            int mid = (low + high) / 2;
            // If the middle color is gold, return the index
            String midColor = fuzzies.get(mid).color;
            if (midColor.equals("gold")) {
                return mid;
            } 
            // If the middle color is alphabetically before gold, search the right half
            else if (midColor.compareTo("gold") < 0) {
                low = mid + 1;
            } 
            // If the middle color is alphabetically after gold, search the left half
            else {
                high = mid - 1;
            }
        }
        // If gold is not found, return -1
        return -1;
    }
}

// Worst case running time (linear search, randomized list):
// In the worst case, gold is at the very end of the list 
// (or not present at all), so the algorithm must check each
// element once. More fuzzies means more checks, so the running
// time grows linearly with the number of fuzzies.
// 
//   T(n) = a·n + b
// 
// As n becomes larger, the linear term dominates the formula, so the running 
// time is O(n).