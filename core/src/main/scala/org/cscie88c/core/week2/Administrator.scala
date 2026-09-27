package org.cscie88c.core.week2

/** An administrator.
  *
  * @param name
  *   the administrator's full name
  * @param email
  *   the administrator's contact email address
  * @param budget
  *   the budget amount under the administrator
  */
class Administrator(name: String, email: String, val budget: Long)
    extends UniversityEmployee(name, email) {
  override def description: String =
    s"${super.description}, Budget: $$${budget}"
}
