package org.cscie88c.core.week3

import org.cscie88c.core.testutils.{StandardTest}

class UtilFunctionsTest extends StandardTest {
  "UtilFunctions" when {
    "with pythTriplesUpto100" should {
      "verify elements in list are pythagorean triples" in {
        val triples = UtilFunctions.pythTriplesUpto100

        // Sample three elements from different positions in the list
        val (x1, y1, z1) = triples.head
        val (x2, y2, z2) = triples(triples.length / 2)
        val (x3, y3, z3) = triples.last

        // Check each sample against the Pythagorean equation directly
        x1 * x1 + y1 * y1 shouldBe z1 * z1
        x2 * x2 + y2 * y2 shouldBe z2 * z2
        x3 * x3 + y3 * y3 shouldBe z3 * z3
      }
    }
  }
}
