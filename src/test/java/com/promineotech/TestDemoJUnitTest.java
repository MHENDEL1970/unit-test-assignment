package com.promineotech;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class TestDemoJUnitTest {

  private TestDemo testDemo;

  @BeforeEach
  void setUp() {
    testDemo = new TestDemo();
  }

  @DisplayName("Parameterized: addPositive behaves correctly for valid and invalid inputs")
  @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}, expectException={3}")
  @MethodSource("com.promineotech.TestDemoJUnitTest#argumentsForAddPositive")
  void assertThatTwoPositiveNumbersAreAddedCorrectly(int a, int b, int expected, boolean expectException) {
    if (!expectException) {
      assertThat(testDemo.addPositive(a, b)).isEqualTo(expected);
    } else {
      assertThatThrownBy(() -> testDemo.addPositive(a, b))
          .isInstanceOf(IllegalArgumentException.class);
    }
  }

  static Stream<Arguments> argumentsForAddPositive() {
    return Stream.of(
        // valid positives
        Arguments.arguments(1, 1, 2, false),
        Arguments.arguments(2, 4, 6, false),
        Arguments.arguments(40, 50, 90, false),
        // zeros or negatives should throw
        Arguments.arguments(0, 1, 0, true),
        Arguments.arguments(1, 0, 0, true),
        Arguments.arguments(-1, 5, 0, true),
        Arguments.arguments(5, -2, 0, true),
        Arguments.arguments(-3, -7, 0, true)
    );
  }
}
