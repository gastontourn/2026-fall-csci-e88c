package org.cscie88c.core.week3

final case class Student(
    name: String,
    email: String,
    subject: String,
    score: Int
) {
  def description: String =
    s"name: ${name}, email: ${email}, subject: ${subject}, score: ${score}"
}

object Student {

  def validateEmail(student: Student): Boolean = student.email.contains("@")

  def averageScoreBySubject(
      subject: String,
      studentList: List[Student]
  ): Double = {
    // Keep only the enrolments for the requested subject, then map to scores
    val scores = studentList.filter(_.subject == subject).map(_.score)

    // Guard the empty case
    if (scores.isEmpty) 0.0 else scores.sum / scores.size
  }

  def averageScoreByStudent(
      student: Student,
      studentList: List[Student]
  ): Double = {
    // Keep only the scores for the requested student matching on email
    val scores = studentList.filter(_.email == student.email).map(_.score)

    // Guard the empty case
    if (scores.isEmpty) 0.0 else scores.sum / scores.size
  }
}
