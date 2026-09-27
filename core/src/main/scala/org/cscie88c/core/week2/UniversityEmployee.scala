package org.cscie88c.core.week2

/** A person employed by the university.
  *
  * @param name
  *   the employee's full name
  * @param email
  *   the employee's contact email address
  */
class UniversityEmployee(val name: String, val email: String) {

  /** A summary description with the name and email of the employee. */
  def description: String =
    s"Name: ${name}, Email: ${email}"
}
