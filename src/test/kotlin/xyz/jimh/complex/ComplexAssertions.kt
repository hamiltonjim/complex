/*
 * Copyright © 2025 Jim Hamilton
 */
package xyz.jimh.complex

import kotlin.math.abs
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.junit.jupiter.api.AssertionFailureBuilder.assertionFailure
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Assertions.assertAll

typealias StringSupplier = (() -> String)?

/**
 * Assertions for unit testing.
 */
object ComplexAssertions {
    private const val EPSILON = Complex.EPSILON

    /**
     * Compare two Complex values, assert that they are equal. Covers the case where one or both
     * values is NaN (implicitly) or Infinite (explicitly).
     */
    fun assertEquals(expected: Complex, actual: Complex, epsilon: Double = EPSILON) {
        if (expected.isInfinite) assertTrue { actual.isInfinite }
        else
            assertAll(
                { assertEquals(expected.re, actual.re, epsilon) },
                { assertEquals(expected.im, actual.im, epsilon) },
            )
    }

    fun assertNotEquals(expected: Complex, actual: Complex, epsilon: Double) {
        assertFalse { abs(expected.re - actual.re) < epsilon && abs(expected.im - actual.im) < epsilon }
    }

    private fun assertEquals(expected: Double, actual: Double, epsilon: Double = EPSILON) {
        assertTrue {
            (expected.isInfinite() && actual.isInfinite()) || abs(expected - actual) < epsilon
        }
    }

    fun assertEqualTo(expected: Complex, actual: Any?, epsilon: Double = EPSILON, message: String? = null) {
        assertTrue(message = message) { expected.equalTo(actual, epsilon) }
    }

    fun assertEqualTo(expected: Number, actual: Complex) {
        assertTrue { expected.equalTo(actual) }
    }

    fun assertNotEqualTo(expected: Complex, actual: Any?) {
        assertFalse { expected.equalTo(actual) }
    }

    fun assertNotEqualTo(expected: Number, actual: Complex) {
        assertFalse { expected.equalTo(actual) }
    }

    fun assertEqualTo(expected: Number, actual: Number, epsilon: Double = EPSILON) {
        assertTrue { expected.toDouble().close(actual.toDouble(), epsilon) }
    }

    fun assertEqualTo(
        expected: Iterable<Any>,
        actual: Any?,
        epsilon: Double = EPSILON,
        messageSupplier: StringSupplier = null
    ) {
        if (expected === actual) return
        if (actual !is Iterable<*>) failNotEqual(expected, actual, messageSupplier)

        actual as Iterable<*>
        expected.zip(actual).forEach { [expected, actual] ->
            when (expected) {
                is Complex -> if (!expected.equalTo(actual, epsilon))
                    failNotEqual(expected, actual, messageSupplier)
                is Number if (actual is Number) -> if (!expected.toDouble().close(actual.toDouble(), epsilon))
                    failNotEqual(expected, actual, messageSupplier)
                else -> Assertions.assertEquals(expected, actual, messageSupplier)
            }
        }
    }

    fun failNotEqual(expected: Any, actual: Any?, messageSupplier: StringSupplier) {
        assertionFailure()
            .message(messageSupplier) //
            .expected(expected) //
            .actual(actual) //
            .buildAndThrow()
    }

}