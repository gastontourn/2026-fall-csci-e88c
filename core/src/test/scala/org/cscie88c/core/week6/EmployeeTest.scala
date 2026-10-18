package org.cscie88c.core.week6

import org.cscie88c.core.testutils.{ StandardTest }

class EmployeeTest extends StandardTest {
  "Employee" should {

    val gaston = Employee("Gaston", 36, 48000)
    val luis   = Employee("Luis", 35, 90000)
    val fausto = Employee("Fausto", 30, 60000)

    "have a default sort order" in {
      // Default order is by name, ascending (ignores age and salary).
      Employee.defaultSortEmployees(List(gaston, luis, fausto)) shouldBe List(fausto, gaston, luis)
    }

    "sort employees by salary" in {
      // Descending by salary.
      Employee.sortEmployeesBySalary(List(gaston, luis, fausto)) shouldBe List(luis, fausto, gaston)
    }
  }
}
