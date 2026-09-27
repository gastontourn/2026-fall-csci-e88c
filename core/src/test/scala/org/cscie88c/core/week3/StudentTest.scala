package org.cscie88c.core.week3

import org.cscie88c.core.testutils.{StandardTest}

class StudentTest extends StandardTest {

  // Fixture: three students across the three subjects
  val gaston1 = Student("Gaston", "gaston@harvard.edu", "English", 60)
  val gaston2 = Student("Gaston", "gaston@harvard.edu", "Math", 70)
  val gaston3 = Student("Gaston", "gaston@harvard.edu", "Science", 80)
  val peter1 = Student("Peter", "peter@harvard.edu", "English", 80)
  val peter2 = Student("Peter", "peter@harvard.edu", "Math", 90)
  val leonid = Student("Leonid", "leonid.harvard.edu", "Science", 100) // no @

  val students = List(gaston1, gaston2, gaston3, peter1, peter2, leonid)

  "Student Management System" when {
    "creating a student" should {
      "have properties - name, email, subject and score" in {
        gaston1.name shouldBe "Gaston"
        gaston1.email shouldBe "gaston@harvard.edu"
        gaston1.subject shouldBe "English"
        gaston1.score shouldBe 60
      }
    }

    "validating an email" should {
      "return true for a valid email" in {
        Student.validateEmail(gaston1) shouldBe true
      }

      "return false for an invalid email" in {
        Student.validateEmail(leonid) shouldBe false
      }
    }

    "averaging scores by subject" should {
      "return the average score for the input subject" in {
        // English: Gaston 60, Peter 80
        Student.averageScoreBySubject("English", students) shouldBe 70.0
      }

      "only include students enrolled in that subject" in {
        // Science: Gaston 80, Leonid 100 — Peter is excluded
        Student.averageScoreBySubject("Science", students) shouldBe 90.0
      }
    }

    "averaging scores by student" should {
      "return the average score for the input student" in {
        // Gaston across all three subjects: 60, 70, 80
        Student.averageScoreByStudent(gaston1, students) shouldBe 70.0
      }

      "average across all of a student's enrolments, not just the input one" in {
        // Passing peter2 (Math) must still pick up his English score
        Student.averageScoreByStudent(peter2, students) shouldBe 85.0
      }
    }
  }

}
