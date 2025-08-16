package com.promineotech;

import java.util.Random;

/**
 * TestDemo contains small demo methods used for unit testing practice.
 */
public class TestDemo {

  /**
   * Adds two positive integers. If either is zero or negative,
   * throws IllegalArgumentException with the specified message.
   *
   * @param a first addend (must be > 0)
   * @param b second addend (must be > 0)
   * @return sum of a and b
   * @throws IllegalArgumentException if a <= 0 or b <= 0
   */
  public int addPositive(int a, int b) {
    if (a <= 0 || b <= 0) {
      throw new IllegalArgumentException("Both parameters must be positive!");
    }
    return a + b;
  }

  // Placeholders for later steps in the assignment (Step 4).
  int getRandomInt() {
    Random random = new Random();
    return random.nextInt(10) + 1;
  }

  public int randomNumberSquared() {
    int n = getRandomInt();
    return n * n;
  }
}
