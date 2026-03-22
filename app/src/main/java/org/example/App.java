package org.example;

import java.util.ArrayList;

public class App {
  public static void main(String[] args) {
    // Default = 1000 iterations
    FuzzyListGenerator generator = new FuzzyListGenerator();
    FuzzyFinder finder = new FuzzyFinder();
    ArrayList<Fuzzy> sorted = generator.sortedRainbowFuzzies();
    ArrayList<Fuzzy> random = generator.randomizedRainbowFuzzies();
    int a = finder.linearSearch(sorted);
    int b = finder.binarySearch(sorted);
    int c = finder.linearSearch(random);
    int d = finder.binarySearch(random);
    System.out.println("Linear (sorted): " + a);
    System.out.println("Binary (sorted): " + b);
    System.out.println("Linear (random): " + c);
    System.out.println("Binary (random): " + d);
  }
}