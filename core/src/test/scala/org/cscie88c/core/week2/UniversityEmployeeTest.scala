package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

class UniversityEmployeeTest extends StandardTest {

  // Test data.
  val edward =
    new UniversityEmployee("Edward Sumitra", "esumitra@g.harvard.edu")
  val ven = new UniversityEmployee("Ven Tadipatri", "vtadipatri@g.harvard.edu")

  "UniversityEmployee" when {
    "instantiated" should {
      "description" should {
        "contain the employee's name" in {
          edward.description should include("Edward Sumitra")
          ven.description should include("Ven Tadipatri")
        }

        "contain the employee's email" in {
          edward.description should include("esumitra@g.harvard.edu")
          ven.description should include("vtadipatri@g.harvard.edu")
        }
      }
    }
  }
}
