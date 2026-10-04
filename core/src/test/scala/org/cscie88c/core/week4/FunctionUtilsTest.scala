package org.cscie88c.core.week4

import org.cscie88c.core.testutils.{StandardTest}

class FunctionUtilsTest extends StandardTest {
  def add5(x: Int): Int = x + 5

  "FunctionUtils" when {
    "calling applyNtimes" should {
      "return the correct value" in {
        FunctionUtils.applyNtimes(3)(0)(add5) shouldEqual 15
        FunctionUtils.applyNtimes(4)(5)(add5) shouldEqual 25
      }

      "work with negative starting values" in {
        FunctionUtils.applyNtimes(4)(-20)(add5) shouldEqual 0
      }

      "return x unchanged when n is 0 or negative" in {
        FunctionUtils.applyNtimes(0)(4)(add5) shouldEqual 4
        FunctionUtils.applyNtimes(-3)(4)(add5) shouldEqual 4
      }
    }

    "calling myPositivePower" should {
      "return the correct value" in {
        FunctionUtils.myPositivePower(2, 2) shouldEqual 4
        FunctionUtils.myPositivePower(3, 3) shouldEqual 27
      }
    }

    "calling deferredExecutor" should {
      "return the result of f and print the log line" in {
        val myDeferredFunction = FunctionUtils.deferredExecutor("CPU Pool")(add5)
        val result = myDeferredFunction(4)
        result shouldEqual 9
      }
    }
  }
}
