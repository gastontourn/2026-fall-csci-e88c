package org.cscie88c.core.week4

import org.cscie88c.core.testutils.{StandardTest}

class ListUtilsTest extends StandardTest {
  "ListUtils" when {
    "calling ones" should {
      "return a list where every element is 1.0" in {
        all(ListUtils.ones(5)) shouldBe 1.0
      }
      "return an empty list for size 0" in {
        ListUtils.ones(0) shouldBe empty
      }
    }

    "calling zeros" should {
      "return a list where every element is 0.0" in {
        all(ListUtils.zeros(5)) shouldBe 0.0
      }
      "return an empty list for size 0" in {
        ListUtils.zeros(0) shouldBe empty
      }
    }

    "calling charCounts" should {
      "return the character frequencies for \"Hello world\"" in {
        ListUtils.charCounts("Hello world") shouldBe Map(
          'H' -> 1, 'e' -> 1, 'l' -> 3, 'o' -> 2,
          'w' -> 1, 'r' -> 1, 'd' -> 1
        )
      }
      "show that \"The quick brown fox jumps over the lazy dog\" is a pangram" in {
        val counts = ListUtils.charCounts("The quick brown fox jumps over the lazy dog".toLowerCase)
        counts.keySet should contain allElementsOf ('a' to 'z')
      }
    }

    "calling topN" should {
      "return the top 2 characters and counts" in {
        ListUtils.topN(2)(ListUtils.charCounts("Hello world")) shouldBe Map(
          'l' -> 3, 'o' -> 2
        )
      }
    }
  }
}
