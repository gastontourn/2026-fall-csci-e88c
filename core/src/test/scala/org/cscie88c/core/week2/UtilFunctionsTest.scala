package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

class UtilFunctionsTest extends StandardTest {

  "UtilFunctions" when {
    "isPalindrome" should {
      "return true for 'tenet'" in {
        UtilFunctions.isPalindrome("tenet") should be(true)
      }
      "return false for 'te net'" in {
        UtilFunctions.isPalindrome("te net") should be(false)
      }
      "return false for 'ten.et'" in {
        UtilFunctions.isPalindrome("ten.et") should be(false)
      }
      "return true for 'racecar'" in {
        UtilFunctions.isPalindrome("racecar") should be(true)
      }
      "return false for 'apple'" in {
        UtilFunctions.isPalindrome("apple") should be(false)
      }
    }

    "median" should {
      "return the single value for a one-element list" in {
        UtilFunctions.median(List(7.0)) should be(7.0)
      }
      "return the middle value for an odd-length list" in {
        UtilFunctions.median(List(1.0, 2.0, 3.0, 4.0, 5.0, 6.0, 7.0)) should be(
          4.0
        )
      }
      "average the two middle values for an even-length list" in {
        UtilFunctions.median(List(1.0, 2.0, 3.0, 4.0)) should be(2.5)
      }
      "sort the list first, so input order does not matter" in {
        UtilFunctions.median(List(5.0, 1.0, 7.0, 4.0, 2.0, 6.0, 3.0)) should be(
          4.0
        )
        UtilFunctions.median(List(9.0, 1.0, 7.0, 3.0)) should be(5.0)
      }
    }
  }
}
