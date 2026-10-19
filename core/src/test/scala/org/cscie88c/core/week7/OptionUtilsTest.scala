package org.cscie88c.core.week7

import org.cscie88c.core.testutils.{ StandardTest }
import scala.util.{Try, Success, Failure}

class OptionUtilsTest extends StandardTest {
  "OptionUtils" when {
    "calling fileCharCount" should {
      "return the correct number of characters in a valid file" in {
        OptionUtils.fileCharCount("data/dirty-retail-data-sample.csv") shouldBe Success(195L)
      }

      "return a Failure for a non-existent file" in {
        OptionUtils.fileCharCount("data/dirty-retail-data-sample.csv-x") shouldBe a [Failure[_]]
      }
    }

    "calling charCountAsString" should {
      "return the character count message for a valid file" in {
        OptionUtils.charCountAsString("data/dirty-retail-data-sample.csv") shouldBe "number of characters: 195"
      }

      "return an error message for a non-existent file" in {
        OptionUtils.charCountAsString("data/dirty-retail-data-sample.csv-x") shouldBe "error opening file"
      }
    }
  }
}
