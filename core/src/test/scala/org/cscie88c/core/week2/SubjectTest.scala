package org.cscie88c.core.week2

import org.cscie88c.core.testutils.{StandardTest}

// write unit tests for Subject below

class SubjectTest extends StandardTest {
  "Subject" when {
    "constructed from a CSV row" should {
      "parse each field into the correct property" in {
        val subject = Subject("1,Physics,true")

        subject.id should be(1)
        subject.name should be("Physics")
        subject.isSTEM should be(true)
      }

      "parse a false isSTEM value" in {
        Subject("4,English,false").isSTEM should be(false)
      }

      "trim leading and trailing whitespace from fields" in {
        val subject = Subject("2, Chemistry , true ")

        subject.name should be("Chemistry")
        subject.isSTEM should be(true)
      }

      "produce a value equal to one built with the field constructor" in {
        Subject("3,Math,true") should be(Subject(3, "Math", true))
      }
    }

    "listing all subjects" should {
      "contain every row in the table" in {
        Subject.allSubjects.length should be(4)
      }
    }
  }

  "stemSubjects" should {
    "return only the subjects flagged as STEM" in {
      Subject.stemSubjects.map(_.name) should be(
        List("Physics", "Chemistry", "Math")
      )
    }

    "exclude non-STEM subjects" in {
      Subject.stemSubjects.map(_.name) should not contain ("English")
    }
  }
}
