/*
 * Copyright © 2025 Jim Hamilton
 */
package xyz.jimh.complex

import kotlin.math.E
import kotlin.math.PI

fun main() {
    val real = -1.0
    val complex = real.sqrt()

    println("1/(1 + j) is ${Complex(1, 1).reciprocal()}")

    println("sqrt(-1) is $complex")

    println("sqrt(j) is ${complex.sqrt()}   -sqrt(j) is ${(-complex).sqrt()}")
    println("rounded to 3 places: " +
            "${complex.sqrt().round(3)}   ${(-complex).sqrt().round(3)}")

    val cmp = 3.0 + 4.0.j()
    val cmp2 = Complex(3.0, 4.0)
    println("real + imag 3 + ${4.0.j()} == Complex(3, 4)? ${cmp == cmp2}")
    println("($cmp) * $complex: ${cmp * complex}")
    println("($cmp) / $complex: ${cmp / complex}")
    println("($cmp) + $complex: ${cmp + complex}")
    println("($cmp) - $complex: ${cmp - complex}")
    println("sqrt($cmp) : ${cmp.sqrt()}")

    val sq = Complex(2, 1)
    println("($sq)^2 is ${sq * sq}")

    val z1 = Complex(3, 4)
    val base = Complex(1, 1)

    println("base is Complex(1,1) == $base")
    println("z1 is Complex(3,4) == $z1")
    println("base^z1 == ${base.pow(z1)}")
    print("Complex(2, 2).pow(Complex(2,-2)) == ")
    println(Complex(2, 2).pow(Complex(2,-2)))
    print("Complex(2, 2) pow Complex(2,-2): ")
    println(Complex(2, 2) pow Complex(2,-2))
    print("Complex(2, 2) pow Complex.J: ")
    println(Complex(2, 2) pow Complex.J)
    print("Complex.J pow Complex.J: ")
    println(Complex.J pow Complex.J)
    print("Complex(5, 10) / Complex.ZERO: ")
    println(Complex(5, 10) / Complex.ZERO)
    print("Complex(5, 10) / 0: ")
    println(Complex(5, 10) / 0)
    print("Complex(Double.POSITIVE_INFINITY): ")
    println(Complex(Double.POSITIVE_INFINITY))
    print("Complex(3) / Complex(9, 6): ")
    println(Complex(3) / Complex(9, 6))
    print("Complex(E) pow Complex(0, PI): ")
    println(Complex(E) pow Complex(0, PI))
    print("expJTheta(PI): ")
    println(expJTheta(PI))
    print("Complex(0, PI).exp(): ")
    println(Complex(0, PI).exp())

    println()
    println("---trig & hyp functions---")
    val halfPi = PI / 2
    print("Complex(halfPi).sin(): ")
    println(Complex(halfPi).sin())
    print("Complex(halfPi).sinh(): ")
    println(Complex(halfPi).sinh())
    print("Complex(halfPi).cos(): ")
    println(Complex(halfPi).cos())
    print("Complex(halfPi).cosh(): ")
    println(Complex(halfPi).cosh())
    print("Complex(halfPi).tan(): ")
    println(Complex(halfPi).tan())
    print("Complex(halfPi).tanh(): ")
    println(Complex(halfPi).tanh())
    print("Complex(halfPi).cot(): ")
    println(Complex(halfPi).cot())
    print("Complex(halfPi).coth(): ")
    println(Complex(halfPi).coth())
    print("Complex(halfPi).sec(): ")
    println(Complex(halfPi).sec())
    print("Complex(halfPi).sech(): ")
    println(Complex(halfPi).sech())
    print("Complex(halfPi).csc(): ")
    println(Complex(halfPi).csc())
    print("Complex(halfPi).csch(): ")
    println(Complex(halfPi).csch())

    print("Complex.ZERO.acsc(): ")
    println(Complex.ZERO.acsc())
    print("Complex.ZERO.asec(): ")
    println(Complex.ZERO.asec())

    println("1/0 == " + Complex.ZERO.reciprocal())
    println("1/∞ == " + Complex.INFINITY.reciprocal())

    print("(Complex.PI_C / 2.0).cos(): ")
    println((Complex.PI_C / 2.0).cos())

    val cmplex = Complex(-4, 4)
    val (rho, theta) = cmplex.polar()
    print("cmplex = Complex(-4, 4): ")
    println("$cmplex has radius $rho and angle $theta (or ${theta * 180 / PI}°)")
    println("also known as ${cmplex.polar()}")

    print("Complex.PI_C.toDouble(): ")
    println(Complex.PI_C.toDouble())
    try {
        print("PI.j().toBigDecimal(): ")
        PI.j().toBigDecimal()
    } catch (e: ArithmeticException) {
        e.printStackTrace()
    }

    // roots
    for (i in 1..10) {
        val square = i * i
        println("square roots of $square are ${Complex(square).roots(2)}")
        println("cube roots of $square are ${Complex(square).roots(3)}")
        println("fourth roots of $square are ${Complex(square).roots(4)}")
    }

    // polar
    val oneJay = 1 + Complex.J
    println("$oneJay == ${oneJay.polar()}")

}

