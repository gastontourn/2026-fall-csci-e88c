package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

class FacultyTest extends StandardTest {
  // Test data.
  val victor = new Faculty("Victor Seow", "seow@fas.harvard.edu", "History101")
  val edward = new Faculty("Edward Sumitra", "esumitra@g.harvard.edu", "CSCIE88C")

  "Faculty" when {
    "instantiated" should {
      "description" should {
        "have a description containing the name" in {
          victor.description should include ("Victor Seow")
          edward.description should include ("Edward Sumitra")
        }

        "have a description containing the email" in {
          victor.description should include ("seow@fas.harvard.edu")
          edward.description should include ("esumitra@g.harvard.edu")
        }

        "have a description containing the course id" in {
          victor.description should include ("History101")
          edward.description should include ("CSCIE88C")
        }
      }
    }
  }
}
