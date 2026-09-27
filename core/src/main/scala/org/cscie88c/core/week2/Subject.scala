package org.cscie88c.core.week2

/** A single entry in the subject table.
  *
  * @param id
  *   unique identifier for the subject
  * @param name
  *   the subject's display name, e.g. "Math"
  * @param isSTEM
  *   true if the subject is STEM
  */
final case class Subject(
    id: Int,
    name: String,
    isSTEM: Boolean
)

object Subject {
  def apply(csvRow: String): Subject = {
    val fields = csvRow.split(",", -1).map(_.trim)
    Subject(
      id = fields(0).toInt,
      name = fields(1),
      isSTEM = fields(2).toBoolean
    )
  }

  val allSubjects: List[Subject] = List(
    "1,Physics,true",
    "2,Chemistry,true",
    "3,Math,true",
    "4,English,false"
  ).map(Subject.apply)

  def stemSubjects: List[Subject] =
    // isSTEM is converted to Boolean once in Subject.apply rather than at each
    // check — the case class type then guarantees a valid boolean everywhere
    // downstream, and malformed rows fail at parse rather than silently later.
    allSubjects
      .filter(_.isSTEM)

}
