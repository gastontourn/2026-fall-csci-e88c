package org.cscie88c.core.week3
import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import org.scalatestplus.scalacheck.ScalaCheckPropertyChecks
import org.scalacheck._

class StudentPropertyTest
    extends AnyFunSuite
    with Matchers
    with ScalaCheckPropertyChecks {

  val studentGen: Gen[Student] = for {
    name <- Gen.oneOf("Gaston", "Peter", "Leonid")
    email <- Gen.const(s"${name.toLowerCase}@harvard.edu")
    subject <- Gen.oneOf("English", "Math", "Science")
    score <- Gen.choose(0, 100)
  } yield Student(name, email, subject, score)

  // complete the student list generator below if attempting bonus problem
  val studentListGen: Gen[List[Student]] = Gen.listOf(studentGen)

  test("description contains name and email") {
    forAll(studentGen) { student =>
      student.description should include(student.name)
      student.description should include(student.email)
    }
  }

  test("average score for Math is less than 100") {
    forAll(studentListGen) { students =>
      Student.averageScoreBySubject("Math", students) should be < 100.0
    }
  }

}
