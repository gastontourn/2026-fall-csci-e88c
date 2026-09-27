package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

// write unit tests for Student below

class StudentTest extends StandardTest {
  "Student" when {
    "constructed from a CSV row" should {
      "parse each field into the correct property" in {
        val student = Student("1,Emmy,Conrart,econrart0@gizmodo.com,Male,China")

        student.id should be(1)
        student.firstName should be("Emmy")
        student.lastName should be("Conrart")
        student.email should be("econrart0@gizmodo.com")
        student.gender should be("Male")
        student.country should be("China")
      }

      "parse a field containing spaces without splitting it" in {
        val student =
          Student("2,Marin,Blasoni,mblasoni1@edublogs.org,Female,United States")

        student.country should be("United States")
      }

      "trim leading and trailing whitespace from fields" in {
        val student = Student(
          "3, Jesse , Chismon , jchismon2@hostgator.com , Male , China "
        )

        student.firstName should be("Jesse")
        student.lastName should be("Chismon")
        student.country should be("China")
      }

      "produce a value equal to one built with the field constructor" in {
        Student(
          "4,Delmore,Scriver,dscriver3@boston.com,Male,United States"
        ) should be(
          Student(
            4,
            "Delmore",
            "Scriver",
            "dscriver3@boston.com",
            "Male",
            "United States"
          )
        )
      }
    }

    "listing all students" should {
      "contain every row in the table" in {
        Student.allStudents.length should be(5)
      }

      "parse the first and last rows correctly" in {
        Student.allStudents.head.firstName should be("Emmy")
        Student.allStudents.last.firstName should be("Jocelyn")
      }
    }
  }

  "studentNamesByCountry" should {
    "return the full names of all students in a country" in {
      Student.studentNamesByCountry("China") should be(
        List("Emmy Conrart", "Jesse Chismon", "Jocelyn Blaxlande")
      )
    }

    "return the full names for a country with a multi-word name" in {
      Student.studentNamesByCountry("United States") should be(
        List("Marin Blasoni", "Delmore Scriver")
      )
    }

    "return an empty list for a country with no students" in {
      Student.studentNamesByCountry("Peru") should be(empty)
    }
  }

  "studentTotalsByCountry" should {
    "return the number of students in a country" in {
      Student.studentTotalsByCountry("China") should be(3)
      Student.studentTotalsByCountry("United States") should be(2)
    }

    "return zero for a country with no students" in {
      Student.studentTotalsByCountry("Peru") should be(0)
    }

    "agree with the length of the name list for the same country" in {
      Student.studentTotalsByCountry("China") should be(
        Student.studentNamesByCountry("China").length
      )
    }
  }
}
