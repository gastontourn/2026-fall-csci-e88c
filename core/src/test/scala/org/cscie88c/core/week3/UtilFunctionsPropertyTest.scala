package org.cscie88c.core.week3

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import org.scalacheck._

class UtilFunctionsPropertyTest
    extends AnyFunSuite
    with Matchers
    with ScalaCheckPropertyChecks {

  val triplesGen: Gen[(Int, Int, Int)] =
    Gen.oneOf(UtilFunctions.pythTriplesUpto100)

  test("mult2 result test") {
    forAll { (x: Int, y: Int) =>
      UtilFunctions.mult2(x, y) shouldBe x * y
    }
  }

  test("mult2 is distributive over addition") {
    forAll { (a: Int, b: Int, c: Int) =>
      UtilFunctions.mult2(a, b + c) shouldBe
        UtilFunctions.mult2(a, b) + UtilFunctions.mult2(a, c)
    }
  }

  test("swapping x and y preserves the pythagorean property") {
    forAll(triplesGen) { case (x, y, z) =>
      UtilFunctions.pythTest(y, x, z) shouldBe true
    }
  }

  test("doubling and swapping x and y preserves the pythagorean property") {
    forAll(triplesGen) { case (x, y, z) =>
      UtilFunctions.pythTest(2 * y, 2 * x, 2 * z) shouldBe true
    }
  }

}
