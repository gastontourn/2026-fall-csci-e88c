package org.cscie88c.core.week2

/** A single entry in the student table.
  *
  * @param id
  *   unique identifier for the student
  * @param firstName
  *   the student's given name
  * @param lastName
  *   the student's family name
  * @param email
  *   the student's email address
  * @param gender
  *   the student's gender
  * @param country
  *   the student's country
  */
final case class Student(
    id: Int,
    firstName: String,
    lastName: String,
    email: String,
    gender: String,
    country: String
)

//noinspection FilterSize
object Student {
  def apply(csvRow: String): Student = {
    val fields = csvRow.split(",", -1).map(_.trim)
    Student(
      id = fields(0).toInt,
      firstName = fields(1),
      lastName = fields(2),
      email = fields(3),
      gender = fields(4),
      country = fields(5)
    )
  }

  val allStudents: List[Student] = List(
    "1,Emmy,Conrart,econrart0@gizmodo.com,Male,China",
    "2,Marin,Blasoni,mblasoni1@edublogs.org,Female,United States",
    "3,Jesse,Chismon,jchismon2@hostgator.com,Male,China",
    "4,Delmore,Scriver,dscriver3@boston.com,Male,United States",
    "5,Jocelyn,Blaxlande,jblaxlande4@europa.eu,Female,China"
  ).map(Student.apply)

  /** Finds the full names of every student in a given country.
    *
    * @param country
    *   the country to filter by, e.g. "China"
    * @return
    *   full names in table order; empty if no student matches
    */
  def studentNamesByCountry(country: String): List[String] =
    allStudents
      .filter(_.country == country)
      .map(student => s"${student.firstName} ${student.lastName}")

  /** Counts the students in a given country.
    *
    * @param country
    *   the country to filter by, e.g. "China"
    * @return
    *   the number of matching students; 0 if none match
    */
  def studentTotalsByCountry(country: String): Int =
    allStudents
      .filter(_.country == country)
      .length
}
