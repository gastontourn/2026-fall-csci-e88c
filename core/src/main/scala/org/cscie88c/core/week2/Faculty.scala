package org.cscie88c.core.week2

/** A faculty member.
  *
  * @param name
  *   the faculty member's full name
  * @param email
  *   the faculty member's contact email address
  * @param courseId
  *   the identifier of the course they teach, e.g. "History101"
  */
class Faculty(name: String, email: String, val courseId: String)
    extends UniversityEmployee(name, email) {
  override def description: String =
    s"${super.description}, Course: ${courseId}"
}
