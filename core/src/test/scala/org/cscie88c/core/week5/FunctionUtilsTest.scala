package org.cscie88c.core.week5

import org.cscie88c.core.testutils.{ StandardTest }
import FunctionUtils.CustomerTransaction

// run using: sbt "testOnly org.cscie88c.week5.FunctionUtilsTest"
class FunctionUtilsTest extends StandardTest {
  "FunctionUtils" when {
    // Problem 1 unit tests
    "calling colorToCode" should {
      "return the correct value for lime" in {
        FunctionUtils.colorToCode("lime") shouldBe ((0, 255, 0))
      }

      "return the correct value for White" in {
        FunctionUtils.colorToCode("White") shouldBe ((255, 255, 255))
      }
    }

    "calling fizzBuzzString" should {
      "return Fizz for a number divisible by 3" in {
        FunctionUtils.fizzBuzzString(9) shouldBe "Fizz"
      }

      "return Buzz for a number divisible by 5" in {
        FunctionUtils.fizzBuzzString(10) shouldBe "Buzz"
      }

      "return FizzBuzz for a number divisible by both 3 and 5" in {
        FunctionUtils.fizzBuzzString(30) shouldBe "FizzBuzz"
      }

      "return the number as a string otherwise" in {
        FunctionUtils.fizzBuzzString(7) shouldBe "7"
      }
    }

    "calling fizzBuzz" should {
      "return the correct list for 6" in {
        FunctionUtils.fizzBuzz(6) shouldBe List("1", "2", "Fizz", "4", "Buzz", "Fizz")
      }
    }
    
    // Problem 2 unit tests
    "calling tanDegrees" should {
      "not be defined at 90 degrees" in {
        FunctionUtils.tanDegrees.isDefinedAt(90.0) shouldBe false
      }

      "not be defined at -90 degrees" in {
        FunctionUtils.tanDegrees.isDefinedAt(-90.0) shouldBe false
      }
    }

    "calling totalHighValueTransactions" should {
      "sum only transactions with an amount greater than 100.0" in {
        val transactions = List(
          CustomerTransaction("c1", "2026-10-01", 50.0),
          CustomerTransaction("c2", "2026-10-02", 150.0),
          CustomerTransaction("c3", "2026-10-03", 200.0),
          CustomerTransaction("c4", "2026-10-04", 100.0)
        )
        FunctionUtils.totalHighValueTransactions(transactions) shouldBe 350.0
      }

      "return 0.0 when there are no high value transactions" in {
        val transactions = List(
          CustomerTransaction("c1", "2026-10-01", 50.0),
          CustomerTransaction("c2", "2026-10-02", 100.0)
        )
        FunctionUtils.totalHighValueTransactions(transactions) shouldBe 0.0
      }
    }

    // Problem 3 unit tests
    "calling flip2" should {
      "reverse the arguments of math.pow" in {
        FunctionUtils.flip2(math.pow)(5, 2) shouldBe 32.0
      }

      "reverse the arguments of a function with different argument types" in {
        val repeat = (s: String, n: Int) => s * n
        FunctionUtils.flip2(repeat)(3, "test ") shouldBe "test test test "
      }
    }

    "calling sampleList" should {
      "return the first 5 elements of a list of Int values" in {
        FunctionUtils.sampleList(List(1, 2, 3, 4, 5, 6, 7)) shouldBe List(1, 2, 3, 4, 5)
      }

      "return the whole list when a list of String values has fewer than 5 elements" in {
        FunctionUtils.sampleList(List("one", "two")) shouldBe List("one", "two")
      }
    }
    
    // Bonus unit tests
  }

}
