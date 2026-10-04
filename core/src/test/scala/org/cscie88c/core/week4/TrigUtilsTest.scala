package org.cscie88c.core.week4

import org.cscie88c.core.testutils.{StandardTest}

class TrigUtilsTest extends StandardTest {
  
  "TrigUtils" when {
    "calling sin" should {
      "return 0.0 for 0.0 degrees" in {
        TrigUtils.sinDegrees(0.0) shouldBe 0.0
      }
      "return 1.0 for 90.0 degrees" in {
        TrigUtils.sinDegrees(90.0) shouldBe 1.0
      }
    }

    "calling cos" should {
      "return 1.0 for 0.0 degrees" in {
        TrigUtils.cosDegrees(0.0) shouldBe 1.0
      }
      // cos(90°) returns ~6.1e-17 due to floating-point rounding
      "return 0.0 for 90.0 degrees" in {
        TrigUtils.cosDegrees(90.0) shouldBe 0.0 +- 1e-10
      }
    }

    "calling squared" should {
      "return 16.0 for 4.0" in {
        TrigUtils.squared(4.0) shouldBe 16.0
      }
      "return 4.0 for -2.0" in {
        TrigUtils.squared(-2.0) shouldBe 4.0
      }
    }
  }
}
