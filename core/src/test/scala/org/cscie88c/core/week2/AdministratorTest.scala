package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

class AdministratorTest extends StandardTest {
  // Test data.
  val malcolm =
    new Administrator("Malcolm Zieto", "mzieto@harvard.edu", 1500800L)
  val gaston =
    new Administrator("Gaston Tourn", "gtourn@g.harvard.edu", 250000L)

  "Administrator" when {
    "instantiated" should {
      "description" should {
        "have a description containing the name" in {
          malcolm.description should include("Malcolm Zieto")
          gaston.description should include("Gaston Tourn")
        }

        "have a description containing the email" in {
          malcolm.description should include("mzieto@harvard.edu")
          gaston.description should include("gtourn@g.harvard.edu")
        }

        "have a description containing the budget" in {
          malcolm.description should include("$1500800")
          gaston.description should include("$25000")
        }
      }
    }
  }
}
